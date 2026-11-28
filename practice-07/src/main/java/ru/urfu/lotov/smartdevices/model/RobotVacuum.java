package ru.urfu.lotov.smartdevices.model;

import java.time.LocalDate;

public class RobotVacuum extends SmartDevice {
    private final double cleaningWidth;
    private double cleanedArea;

    public RobotVacuum(int serialNumber, double powerUse, double powerCharge,
                       double cleaningWidth, String manufacturer, LocalDate manufacturedOn){
        super(serialNumber, DeviceType.ROBOT_VACUUM, powerUse, powerCharge, manufacturer, manufacturedOn);
        if (!Double.isFinite(cleaningWidth) || cleaningWidth <= 0){
            throw new IllegalArgumentException("Ширина уборки должна быть конечной и положительной");
        }
        this.cleaningWidth = cleaningWidth;
    }

    @Override
    public void tick(){
        requireRunning();

        consumePower();
        cleanedArea += cleaningWidth;
    }

    public double getCleaningWidth(){
        return cleaningWidth;
    }

    public double getCleanedArea(){
        return cleanedArea;
    }

    @Override
    public String toString(){
        return "RobotVacuum{serialNumber=" + getSerialNumber() +
                ", powerUse=" + getPowerUse() +
                ", powerCharge=" + getPowerCharge() +
                ", running=" + isRunning() +
                ", cleaningWidth=" + cleaningWidth +
                ", cleanedArea=" + cleanedArea + "}";
    }
}
