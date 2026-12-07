package ru.urfu.lotov.smartdevices.app;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.urfu.lotov.smartdevices.service.DeviceStorage;
import ru.urfu.lotov.smartdevices.model.RobotVacuum;
import ru.urfu.lotov.smartdevices.model.SelfDrivingCar;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleMenuTest {
    @TempDir
    Path directory;

    @Test
    void savesValidKettleAndRejectsInvalidInput() throws IOException {
        DeviceStorage storage = new DeviceStorage(directory.resolve("devices.json"));
        String commands = "2\ninvalid\n2\n1\n202\n7\n60\n1.7\nBosch\n2023-06-01\n0\n";

        new ConsoleMenu(storage, new ConsoleInput(new Scanner(commands))).run();

        assertEquals(1, storage.load().size());
        assertEquals(202, storage.load().getFirst().getSerialNumber());
    }

    @Test
    void endsWhenInputCloses() throws IOException {
        DeviceStorage storage = new DeviceStorage(directory.resolve("devices.json"));
        String[] inputs = {"", "2\n", "2\n1\n", "2\n1\n1\n", "2\n1\n1\n2\n",
                "2\n1\n1\n2\n3\n", "2\n1\n1\n2\n3\n1.5\n",
                "2\n1\n1\n2\n3\n1.5\nBosch\n", "4\n", "5\n"};
        for (String commands : inputs) {
            new ConsoleMenu(storage, new ConsoleInput(new Scanner(commands))).run();
            assertTrue(storage.load().isEmpty());
        }
    }

    @Test
    void addsDifferentDevicesAndSavesChargeAfterWork() throws IOException {
        DeviceStorage storage = new DeviceStorage(directory.resolve("devices.json"));
        String commands = "2\n2\n101\n10\n30\n0.3\niRobot\n2021-03-15\n"
                + "2\n3\n202\n20\n50\n60\nTesla\n2023-06-01\n"
                + "4\n101\n6\n0\n";

        new ConsoleMenu(storage, new ConsoleInput(new Scanner(commands))).run();

        var devices = storage.load();
        assertEquals(2, devices.size());
        assertInstanceOf(RobotVacuum.class, devices.get(0));
        assertInstanceOf(SelfDrivingCar.class, devices.get(1));
        assertEquals(20, devices.get(0).getPowerCharge());
        assertEquals(50, devices.get(1).getPowerCharge());
    }
}
