package org.example.task1;

public abstract class SmartDevice implements Comparable<SmartDevice> {
    private final int serialNumber;
    private final String deviceType;
    private final double powerUse;
    private double powerCharge;
    private boolean running;

    public SmartDevice(int serialNumber, String deviceType, double powerUse, double powerCharge){
        this.serialNumber = serialNumber;
        this.deviceType = deviceType;
        this.powerUse = powerUse;
        setPowerCharge(powerCharge);
    }

    public void turnOn(){
        running = true;
    }

    public void turnOff(){
        running = false;
    }

    public void setPowerCharge(double level){
        if (level < 0){
            throw new IllegalArgumentException("charge cannot be <0");
        }
        powerCharge = level;
    }

    public int getSerialNumber(){
        return serialNumber;
    }

    public String getDeviceType(){
        return deviceType;
    }

    public double getPowerUse(){
        return powerUse;
    }

    public double getPowerCharge(){
        return powerCharge;
    }

    public boolean isRunning(){
        return running;
    }

    public abstract void tick();

    protected void consumePower(){
        if (!running){
            return;
        }

        double nextCharge = powerCharge - powerUse;
        setPowerCharge(Math.max(0, nextCharge));

        if (powerCharge == 0){
            turnOff();
        }
    }

    @Override
    public String toString(){
        return "SmartDevice{serialNumber=" + serialNumber +
                ", deviceType='" + deviceType + '\'' +
                ", powerUse=" + powerUse +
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
        int powerComparison = Double.compare(powerUse, other.powerUse);
        if (powerComparison != 0){
            return powerComparison;
        }
        return Integer.compare(serialNumber, other.serialNumber);
    }
}
