package org.example.task1;

import java.time.LocalDate;

public class SelfDrivingCar extends SmartDevice {
    private final double speed;  // km per tick
    private double mileage;

    public SelfDrivingCar(int serialNumber, double powerUse, double powerCharge,
                          double speed, String manufacturer, LocalDate manufacturedOn){
        super(serialNumber, DeviceType.SELF_DRIVING_CAR, powerUse, powerCharge, manufacturer, manufacturedOn);
        if (speed < 0){
            throw new IllegalArgumentException("speed cannot be <0");
        }
        this.speed = speed;
    }

    @Override
    public void tick(){
        if (!isRunning()){
            return;
        }

        consumePower();
        mileage += speed;
    }

    public double getSpeed(){
        return speed;
    }

    public double getMileage(){
        return mileage;
    }

    @Override
    public String toString(){
        return "SelfDrivingCar{serialNumber=" + getSerialNumber() +
                ", powerUse=" + getPowerUse() +
                ", powerCharge=" + getPowerCharge() +
                ", running=" + isRunning() +
                ", speed=" + speed +
                ", mileage=" + mileage + "}";
    }
}
