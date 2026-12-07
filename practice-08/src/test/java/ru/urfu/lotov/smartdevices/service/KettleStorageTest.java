package ru.urfu.lotov.smartdevices.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.urfu.lotov.smartdevices.model.SmartKettle;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KettleStorageTest {
    @TempDir
    Path directory;

    @Test
    void savesAndRestoresCatalog() throws IOException {
        Path path = directory.resolve("kettles.json");
        KettleStorage storage = new KettleStorage(path);
        assertTrue(storage.load().isEmpty());
        storage.save(List.of(new SmartKettle(202, 7, 60, 1.7, "Bosch", LocalDate.of(2023, 6, 1))));

        SmartKettle restored = new KettleStorage(path).load().getFirst();
        assertEquals(202, restored.getSerialNumber());
        assertEquals  (7, restored.getPowerUse());
        assertEquals(60, restored.getPowerCharge());
        assertEquals(1.7, restored.getVolume());
        assertEquals("Bosch", restored.getSystemInfo().manufacturer());
        assertEquals(LocalDate.of(2023, 6, 1), restored.getSystemInfo().manufacturedOn());
    }

    @Test
    void invalidFileIsNotOverwritten() throws IOException {
        Path path = directory.resolve("kettles.json");
        Files.writeString(path, "invalid json");
        assertThrows(IOException.class, () -> new KettleStorage(path).load());
        assertEquals("invalid json", Files.readString(path));
    }
}
