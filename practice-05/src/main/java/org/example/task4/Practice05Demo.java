package org.example.task4;

import org.example.task1.RobotVacuum;
import org.example.task1.SmartDevice;
import org.example.task1.SmartKettle;
import org.example.task2.DeviceProcessor;
import org.example.task3.DeviceSorter;

import java.util.ArrayList;
import java.util.List;

public final class Practice05Demo {
    private Practice05Demo(){
    }

    public static void run(){
        System.out.println("=== smart devices ===");

        List<SmartDevice> devices = new ArrayList<>();
        devices.add(new RobotVacuum(101, 12.5, 100, 0.35));
        devices.add(new SmartKettle(202, 7.0, 60, 1.7));
        devices.add(new RobotVacuum(303, 9.0, 40, 0.30));
        devices.add(new SmartKettle(404, 15.0, 80, 1.0));

        System.out.println("\n--- processing as same type ---");
        DeviceProcessor.printAll(devices);
        System.out.println("total energy consumption: " + DeviceProcessor.totalPowerUse(devices));

        System.out.println("\n--- device work for 5 ticks ---");
        for (SmartDevice device : devices){
            device.turnOn();
        }
        for (int i = 0; i < 5; i++){
            DeviceProcessor.tickAll(devices);
        }
        DeviceProcessor.printAll(devices);

        System.out.println("\n--- sorted by power use ---");
        DeviceSorter.sortByPowerUse(devices);
        DeviceProcessor.printAll(devices);
    }
}
