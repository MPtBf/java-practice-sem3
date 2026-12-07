package ru.urfu.lotov.smartdevices.app;

import ru.urfu.lotov.smartdevices.model.SmartKettle;
import ru.urfu.lotov.smartdevices.service.KettleStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public final class Practice08Demo {
    private Practice08Demo() {}

    public static void run(){
        Path path = Path.of("kettles.json").toAbsolutePath();
        KettleStorage storage = new KettleStorage(path);
        System.out.println("data file: " + path);
        try {
            List<SmartKettle> kettles = storage.load();
            System.out.println("loaded kettles:");
            kettles.forEach(System.out::println);

            if (kettles.isEmpty()){
                kettles.add(new SmartKettle(202, 7, 60, 1.7, "Bosch", LocalDate.of(2023, 6, 1)));
                kettles.add(new SmartKettle(303, 14, 90, 12.8, "Tesla", LocalDate.of(2026, 12, 05)));
                storage.save(kettles);
                System.out.println("new kettles added and saved");
            }
        } catch (IOException exception) {
            System.err.println("error with file kettles.json: " + exception.getMessage());
        }
    }
}
