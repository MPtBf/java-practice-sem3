package ru.urfu.lotov.smartdevices.model;

import java.time.LocalDate;

import ru.urfu.lotov.smartdevices.exception.DeviceUnchargedException;
import ru.urfu.lotov.smartdevices.exception.DeviceStateException;

public abstract class SmartDevice implements Comparable<SmartDevice> {
    private final int serialNumber;
    private final DeviceType deviceType;
    private final SystemInfo systemInfo;
    private double powerCharge;
    private boolean running;

    public SmartDevice(int serialNumber, DeviceType deviceType, double powerUse,
                       double powerCharge, String manufacturer, LocalDate manufacturedOn){
        if (serialNumber <= 0){
            throw new IllegalArgumentException("Серийный номер должен быть положительным");
        }
        if (powerUse <= 0 || !Double.isFinite(powerUse)){
            throw new IllegalArgumentException("Расход энергии должен быть конечным и положительным");
        }
        if (powerCharge < 0 || !Double.isFinite(powerCharge)){
            throw new IllegalArgumentException("Заряд должен быть конечным и неотрицательным");
        }
        this.serialNumber = serialNumber;
        this.deviceType = deviceType;
        this.systemInfo = new SystemInfo(powerUse, manufacturedOn, manufacturer);
        setPowerCharge(powerCharge);
    }

    public void turnOn(){
        if (running){
            throw new DeviceStateException("Устройство #" + serialNumber + " уже включено");
        }
        if (powerCharge == 0){
            throw new DeviceUnchargedException("Устройство #" + serialNumber + " разряжено");
        }
        running = true;
    }

    public void turnOff(){
        running = false;
    }

    public void setPowerCharge(double level){
        if (level < 0 || !Double.isFinite(level)){
            throw new IllegalArgumentException("Заряд должен быть конечным и неотрицательным");
        }
        powerCharge = level;
    }

    public int getSerialNumber(){
        return serialNumber;
    }

    public DeviceType getDeviceType(){
        return deviceType;
    }

    public double getPowerUse(){
        return systemInfo.powerUse();
    }

    public SystemInfo getSystemInfo(){
        return systemInfo;
    }

    public double getPowerCharge(){
        return powerCharge;
    }

    public boolean isRunning(){
        return running;
    }

    public abstract void tick();

    protected void requireRunning(){
        if (!running){
            throw new DeviceStateException("Устройство #" + serialNumber + " выключено");
        }
    }

    protected void consumePower(){
        if (!running){
            return;
        }

        double nextCharge = powerCharge - getPowerUse();
        setPowerCharge(Math.max(0, nextCharge));

        if (powerCharge == 0){
            turnOff();
        }
    }

    @Override
    public String toString(){
        return "SmartDevice{serialNumber=" + serialNumber +
                ", deviceType=" + deviceType +
                ", powerUse=" + getPowerUse() +
                ", systemInfo=" + systemInfo +
                ", powerCharge=" + powerCharge +
                ", running=" + running + "}";
    }

    @Override
    public boolean equals(Object object){
        if (this == object){
            return true;
        }
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        SmartDevice smartDevice = (SmartDevice) object;
        return serialNumber == smartDevice.serialNumber;
    }

    @Override
    public int hashCode(){
        return Integer.hashCode(serialNumber);
    }

    @Override
    public int compareTo(SmartDevice other){
        // max powerUse. if equal, max serial number
        int powerComparison = Double.compare(getPowerUse(), other.getPowerUse());
        if (powerComparison != 0){
            return powerComparison;
        }
        return Integer.compare(serialNumber, other.serialNumber);
    }
}
