package org.example.task1;

import java.time.LocalDate;

public record SystemInfo(double powerUse, LocalDate manufacturedOn, String manufacturer) implements Comparable<SystemInfo> {
    @Override 
    public int compareTo(SystemInfo other){
        int byManufacturer = manufacturer.compareTo(other.manufacturer);
        if (byManufacturer != 0) 
            return byManufacturer;
        int byDate = manufacturedOn.compareTo(other.manufacturedOn);
        if (byDate != 0)
            return byDate;
        return Double.compare(powerUse, other.powerUse); // primitive double has not .conpareTo
    }
}
