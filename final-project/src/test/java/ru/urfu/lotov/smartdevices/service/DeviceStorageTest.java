package ru.urfu.lotov.smartdevices.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.urfu.lotov.smartdevices.model.RobotVacuum;
import ru.urfu.lotov.smartdevices.model.SelfDrivingCar;
import ru.urfu.lotov.smartdevices.model.SmartDevice;
import ru.urfu.lotov.smartdevices.model.SmartKettle;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DeviceStorageTest {
    @TempDir
    Path directory;

    @Test
    void savesAndRestoresAllDeviceTypes() throws IOException {
        DeviceStorage storage = new DeviceStorage(directory.resolve("devices.json"));
        LocalDate date = LocalDate.of(2023, 6, 1);
        storage.save(List.of(new SmartKettle(1, 7, 60, 1.7, "Bosch", date),
                new RobotVacuum(2, 9, 40, 0.3, "Xiaomi", date),
                new SelfDrivingCar(3, 20, 500, 60, "Tesla", date)));

        List<SmartDevice> restored = storage.load();
        assertEquals(3, restored.size());
        assertEquals(1.7, assertInstanceOf(SmartKettle.class, restored.get(0)).getVolume());
        assertEquals(0.3, assertInstanceOf(RobotVacuum.class, restored.get(1)).getCleaningWidth());
        assertEquals(60, assertInstanceOf(SelfDrivingCar.class, restored.get(2)).getSpeed());
        assertEquals("Tesla", restored.get(2).getSystemInfo().manufacturer());
    }

    @Test
    void missingFileReturnsEmptyCatalog() throws IOException {
        DeviceStorage storage = new DeviceStorage(directory.resolve("devices.json"));
        assertTrue(storage.load().isEmpty());
    }

    @Test
    void rejectsInvalidFile() throws IOException {
        Path path = directory.resolve("devices.json");
        Files.writeString(path, "null");
        DeviceStorage storage = new DeviceStorage(path);
        assertThrows(IOException.class, storage::load);
        assertEquals("null", Files.readString(path));
    }

    @Test
    void failedSaveKeepsExistingDestinationAndRemovesTemporaryFile() throws IOException {
        Path destination = Files.createDirectory(directory.resolve("devices.json"));
        Path marker = Files.writeString(destination.resolve("marker.txt"), "original");
        DeviceStorage storage = new DeviceStorage(destination);

        assertThrows(IOException.class, () -> storage.save(List.of()));
        assertEquals("original", Files.readString(marker));
        try (var files = Files.list(directory)) {
            assertEquals(1, files.count());
        }
    }
}
