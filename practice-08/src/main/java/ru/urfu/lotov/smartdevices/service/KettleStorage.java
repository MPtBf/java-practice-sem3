package ru.urfu.lotov.smartdevices.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.urfu.lotov.smartdevices.model.SmartKettle;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Хранение каталога чайников: паспортные данные и текущий заряд. */
public class KettleStorage {
    private final Path path;
    private final ObjectMapper mapper = new ObjectMapper();

    public KettleStorage(Path path){
        this.path = path;
    }

    public List<SmartKettle> load() throws IOException {
        if (Files.notExists(path)){
            return new ArrayList<>();
        }
        List<KettleData> data = mapper.readValue(path.toFile(), new TypeReference<List<KettleData>>() {});
        List<SmartKettle> kettles = new ArrayList<>();
        try {
            for (KettleData item : data){
                kettles.add(new SmartKettle(item.serialNumber(), item.powerUse(), item.powerCharge(),
                        item.volume(), item.manufacturer(), LocalDate.parse(item.manufacturedOn())));
            }
        } catch (RuntimeException exception) {
            throw new IOException("Некорректные данные в файле " + path, exception);
        }
        return kettles;
    }

    public void save(List<SmartKettle> kettles) throws IOException {
        List<KettleData> data = kettles.stream().map(kettle -> new KettleData(
                kettle.getSerialNumber(), kettle.getPowerUse(), kettle.getPowerCharge(),
                kettle.getVolume(), kettle.getSystemInfo().manufacturer(),
                kettle.getSystemInfo().manufacturedOn().toString())).toList();
        mapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), data);
    }

    public record KettleData(int serialNumber, double powerUse, double powerCharge,
            double volume, String manufacturer, String manufacturedOn) {}
}
