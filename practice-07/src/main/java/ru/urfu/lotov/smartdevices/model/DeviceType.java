package ru.urfu.lotov.smartdevices.model;

public enum DeviceType {
    ROBOT_VACUUM("Робот-пылесос", 24),
    SMART_KETTLE("Умный чайник", 72),
    SELF_DRIVING_CAR("Беспилотный автомобиль", 720);

    private final String displayName;
    private final int maintenanceIntervalHours;

    DeviceType(String displayName, int maintenanceIntervalHours){
        this.displayName = displayName;
        this.maintenanceIntervalHours = maintenanceIntervalHours;
    }

    public String getDisplayName(){
        return displayName;
    }

    public int getMaintenanceIntervalHours(){
        return maintenanceIntervalHours;
    }

    @Override
    public String toString(){
        return displayName;
    }
}
