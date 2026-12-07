package ru.urfu.lotov.smartdevices.service;

import ru.urfu.lotov.smartdevices.model.SmartDevice;

import java.util.List;

public final class DeviceSorter {
    private DeviceSorter(){
    }

    public static void sortByPowerUse(List<SmartDevice> devices){
        devices.sort(null); // use default Comparable interface comparator
    }
}
