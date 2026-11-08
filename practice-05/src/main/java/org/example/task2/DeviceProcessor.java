package org.example.task2;

import org.example.task1.SmartDevice;

import java.util.List;

public final class DeviceProcessor {
    private DeviceProcessor(){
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
            device.tick();
        }
    }
}
