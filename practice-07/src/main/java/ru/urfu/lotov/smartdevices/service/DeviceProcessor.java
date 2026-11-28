package ru.urfu.lotov.smartdevices.service;

import ru.urfu.lotov.smartdevices.model.DeviceType;
import ru.urfu.lotov.smartdevices.model.SmartDevice;
import ru.urfu.lotov.smartdevices.model.SystemInfo;

import java.util.ArrayList;
import java.util.List;

public final class DeviceProcessor {
    private DeviceProcessor(){ // запрещает создание экземпляров этого класса
    }

    public static void printAll(List<SmartDevice> devices){
        for (SmartDevice device : devices){
            System.out.println(device);
        }
    }

    public static double totalPowerUse(List<SmartDevice> devices){
        double total = 0;
        for (SmartDevice device : devices){
            total += device.getPowerUse();
        }
        return total;
    }

    public static void tickAll(List<SmartDevice> devices){
        for (SmartDevice device : devices){
            if (device.isRunning()){
                device.tick();
            }
        }
    }

    public static void printMaintenancePlan(List<SmartDevice> devices){
        for (SmartDevice device : devices){
            DeviceType type = device.getDeviceType();
            System.out.println(type.getDisplayName() + " #" + device.getSerialNumber()
                    + " - " + MaintenancePlanner.planFor(type));
        }
    }

    public static void printSortedBySystemInfo(List<SmartDevice> devices){
        List<SmartDevice> sorted = new ArrayList<>(devices);
        sorted.sort((a, b) -> a.getSystemInfo().compareTo(b.getSystemInfo()));
        for (SmartDevice device : sorted){
            SystemInfo info = device.getSystemInfo();
            System.out.println(device.getDeviceType().getDisplayName()
                    + " #" + device.getSerialNumber()
                    + ", производитель: " + info.manufacturer()
                    + ", дата выпуска: " + info.manufacturedOn()
                    + ", потребление: " + info.powerUse());
        }
    }
}
