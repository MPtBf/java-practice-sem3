package org.example.task1;

public class SmartKettle extends SmartDevice {
    private final double volume;
    private double temperature;

    public SmartKettle(int serialNumber, double powerUse, double powerCharge,
                       double volume){
        super(serialNumber, "smart kettle", powerUse, powerCharge);
        this.volume = volume;
        this.temperature = 20;
    }

    @Override
    public void tick(){
        if (!isRunning()){
            return;
        }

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
