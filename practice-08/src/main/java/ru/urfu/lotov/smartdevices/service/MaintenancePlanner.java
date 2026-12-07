package ru.urfu.lotov.smartdevices.service;

import ru.urfu.lotov.smartdevices.model.DeviceType;

public final class MaintenancePlanner {
    private MaintenancePlanner(){
    }

    // switch expression over enum: different maintenance for each device type
    public static String maintenanceAction(DeviceType type){
        return switch (type){
            case ROBOT_VACUUM -> "заменить фильтр, проверить щётки и датчики";
            case SMART_KETTLE -> "удалить накипь, проверить нагревательный элемент";
            case SELF_DRIVING_CAR -> "проверить шины, тормоза и калибровку автопилота";
        };
    }

    public static String planFor(DeviceType type){
        return "каждые " + type.getMaintenanceIntervalHours() + " ч: "
                + maintenanceAction(type);
    }
}
