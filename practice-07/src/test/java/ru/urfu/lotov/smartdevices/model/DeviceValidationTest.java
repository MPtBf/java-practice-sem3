package ru.urfu.lotov.smartdevices.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DeviceValidationTest {
    private static final LocalDate DATE = LocalDate.of(2023, 6, 1);

    @Test
    void validatesPowerUse(){
        assertThrows(IllegalArgumentException.class, () -> new SystemInfo(-1, DATE, "Bosch"));
        assertThrows(IllegalArgumentException.class, () -> new SystemInfo(Double.NaN, DATE, "Bosch"));
        assertThrows(IllegalArgumentException.class, () -> new SystemInfo(Double.POSITIVE_INFINITY, DATE, "Bosch"));
        assertDoesNotThrow(() -> new SystemInfo(0, DATE, "Bosch"));
    }

    @Test
    void validatesManufacturerAndDate(){
        assertThrows(NullPointerException.class, () -> new SystemInfo(1, null, "Bosch"));
        assertThrows(NullPointerException.class, () -> new SystemInfo(1, DATE, null));
        assertThrows(IllegalArgumentException.class, () -> new SystemInfo(1, DATE, "  "));
        assertDoesNotThrow(() -> new SystemInfo(1, DATE, "Bosch"));
    }

    @Test
    void validatesKettleVolume(){
        for (double volume : new double[]{-1, 0, Double.NaN, Double.POSITIVE_INFINITY}){
            assertThrows(IllegalArgumentException.class, () -> new SmartKettle(1, 1, 1, volume, "Bosch", DATE));
        }
        assertDoesNotThrow(() -> new SmartKettle(1, 1, 1, 0.1, "Bosch", DATE));
    }

    @Test
    void validatesCleaningWidth(){
        for (double width : new double[]{-1, 0, Double.NaN, Double.POSITIVE_INFINITY}){
            assertThrows(IllegalArgumentException.class, () -> new RobotVacuum(1, 1, 1, width, "iRobot", DATE));
        }
        assertDoesNotThrow(() -> new RobotVacuum(1, 1, 1, 0.1, "iRobot", DATE));
    }

    @Test
    void validatesSerialNumber(){
        assertThrows(IllegalArgumentException.class, () -> new SmartKettle(-1, 1, 1, 1, "Bosch", DATE));
        assertThrows(IllegalArgumentException.class, () -> new SmartKettle(0, 1, 1, 1, "Bosch", DATE));
        assertDoesNotThrow(() -> new SmartKettle(1, 1, 1, 1, "Bosch", DATE));
    }
}
