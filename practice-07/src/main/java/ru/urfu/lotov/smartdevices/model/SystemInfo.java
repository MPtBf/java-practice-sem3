package ru.urfu.lotov.smartdevices.model;

import java.time.LocalDate;
import java.util.Objects;

public record SystemInfo(double powerUse, LocalDate manufacturedOn, String manufacturer) implements Comparable<SystemInfo> {
    public SystemInfo {
        if (!Double.isFinite(powerUse) || powerUse < 0){
            throw new IllegalArgumentException("Потребление энергии должно быть конечным и неотрицательным");
        }
        Objects.requireNonNull(manufacturedOn, "Дата выпуска не должна отсутствовать");
        Objects.requireNonNull(manufacturer, "Производитель не должен отсутствовать");
        if (manufacturer.isBlank()){
            throw new IllegalArgumentException("Производитель не должен быть пустым");
        }
    }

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
