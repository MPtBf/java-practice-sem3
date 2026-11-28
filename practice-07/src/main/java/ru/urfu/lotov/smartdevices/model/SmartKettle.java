package ru.urfu.lotov.smartdevices.model;

import java.time.LocalDate;

public class SmartKettle extends SmartDevice {
    private final double volume;
    private double temperature;

    public SmartKettle(int serialNumber, double powerUse, double powerCharge,
                       double volume, String manufacturer, LocalDate manufacturedOn){
        super(serialNumber, DeviceType.SMART_KETTLE, powerUse, powerCharge, manufacturer, manufacturedOn);
        if (!Double.isFinite(volume) || volume <= 0){
            throw new IllegalArgumentException("Объём чайника должен быть конечным и положительным");
        }
        this.volume = volume;
        this.temperature = 20;
    }

    @Override
    public void tick(){
        requireRunning();

        consumePower();

        // water cant be >100*C
        temperature = Math.min(100, temperature + 5);
    }

    public double getVolume(){
        return volume;
    }

    public double getTemperature(){
        return temperature;
    }

    @Override
    public String toString(){
        return "SmartKettle{serialNumber=" + getSerialNumber() +
                ", powerUse=" + getPowerUse() +
                ", powerCharge=" + getPowerCharge() +
                ", running=" + isRunning() +
                ", volume=" + volume +
                ", temperature=" + temperature + "}";
    }
}
