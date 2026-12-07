package ru.urfu.lotov.smartdevices.model;

import org.junit.jupiter.api.Test;
import ru.urfu.lotov.smartdevices.exception.DeviceStateException;
import ru.urfu.lotov.smartdevices.exception.DeviceUnchargedException;
import ru.urfu.lotov.smartdevices.service.DeviceProcessor;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DeviceStateTest {
    private static final LocalDate DATE = LocalDate.of(2023, 6, 1);

    @Test
    void cannotTurnOnDischargedDevice(){
        SmartDevice device = new SmartKettle(1, 1, 0, 1, "Bosch", DATE);
        assertThrows(DeviceUnchargedException.class, device::turnOn);
        assertFalse(device.isRunning());
        device.setPowerCharge(1);
        assertDoesNotThrow(device::turnOn);
    }

    @Test
    void cannotTurnOnRunningDevice(){
        SmartDevice device = new SmartKettle(1, 1, 10, 1, "Bosch", DATE);
        device.turnOn();
        assertThrows(DeviceStateException.class, device::turnOn);
        assertTrue(device.isRunning());
    }

    @Test
    void cannotTickStoppedDevices(){
        List<SmartDevice> devices = List.of(
                new SmartKettle(1, 1, 10, 1, "Bosch", DATE),
                new RobotVacuum(2, 1, 10, 1, "iRobot", DATE),
                new SelfDrivingCar(3, 1, 10, 1, "Tesla", DATE));
        for (SmartDevice device : devices){
            assertThrows(DeviceStateException.class, device::tick);
            device.turnOn();
            assertDoesNotThrow(device::tick);
        }
    }

    @Test
    void tickAllSkipsStoppedDevices(){
        SmartDevice device = new SmartKettle(1, 1, 1, 1, "Bosch", DATE);
        device.turnOn();
        DeviceProcessor.tickAll(List.of(device));
        assertFalse(device.isRunning());
        assertDoesNotThrow(() -> DeviceProcessor.tickAll(List.of(device)));
    }
}
