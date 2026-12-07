package ru.urfu.lotov.smartdevices.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.urfu.lotov.smartdevices.model.DeviceType;
import ru.urfu.lotov.smartdevices.model.RobotVacuum;
import ru.urfu.lotov.smartdevices.model.SelfDrivingCar;
import ru.urfu.lotov.smartdevices.model.SmartDevice;
import ru.urfu.lotov.smartdevices.model.SmartKettle;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DeviceStorage {
    private final Path path;
    private final ObjectMapper mapper = new ObjectMapper();

    public DeviceStorage(Path path) {
        this.path = path;
    }

    public List<SmartDevice> load() throws IOException {
        if (Files.notExists(path)) {
            return new ArrayList<>();
        }
        List<DeviceData> data = mapper.readValue(path.toFile(), new TypeReference<List<DeviceData>>() {});
        try {
            List<SmartDevice> devices = new ArrayList<>();
            for (DeviceData item : data) {
                LocalDate date = LocalDate.parse(item.manufacturedOn());
                devices.add(switch (item.type()) {
                    case SMART_KETTLE -> new SmartKettle(item.serialNumber(), item.powerUse(),
                            item.powerCharge(), item.parameter(), item.manufacturer(), date);
                    case ROBOT_VACUUM -> new RobotVacuum(item.serialNumber(), item.powerUse(),
                            item.powerCharge(), item.parameter(), item.manufacturer(), date);
                    case SELF_DRIVING_CAR -> new SelfDrivingCar(item.serialNumber(), item.powerUse(),
                            item.powerCharge(), item.parameter(), item.manufacturer(), date);
                });
            }
            return devices;
        } catch (RuntimeException exception) {
            throw new IOException("Некорректные данные в файле " + path, exception);
        }
    }

    public void save(List<SmartDevice> devices) throws IOException {
        List<DeviceData> data = new ArrayList<>();
        for (SmartDevice device : devices) {
            double parameter = switch (device.getDeviceType()) {
                case SMART_KETTLE -> ((SmartKettle) device).getVolume();
                case ROBOT_VACUUM -> ((RobotVacuum) device).getCleaningWidth();
                case SELF_DRIVING_CAR -> ((SelfDrivingCar) device).getSpeed();
            };
            data.add(new DeviceData(device.getDeviceType(), device.getSerialNumber(),
                    device.getPowerUse(), device.getPowerCharge(), parameter,
                    device.getSystemInfo().manufacturer(), device.getSystemInfo().manufacturedOn().toString()));
        }
        byte[] json = mapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(data);
        Path destination = path.toAbsolutePath();
        Path temporary = Files.createTempFile(destination.getParent(), "devices-", ".tmp");
        try {
            Files.write(temporary, json);
            try {
                Files.move(temporary, destination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    public record DeviceData(DeviceType type, int serialNumber, double powerUse, double powerCharge,
                             double parameter, String manufacturer, String manufacturedOn) {}

}
