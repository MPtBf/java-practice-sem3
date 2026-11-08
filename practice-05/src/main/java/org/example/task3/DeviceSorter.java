package org.example.task3;

import org.example.task1.SmartDevice;

import java.util.List;

public final class DeviceSorter {
    private DeviceSorter(){
    }

    public static void sortByPowerUse(List<SmartDevice> devices){
        devices.sort(null); // use default Comparable interface comparator
    }
}
