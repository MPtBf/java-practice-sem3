package ru.urfu.lotov.smartdevices.service;

import ru.urfu.lotov.smartdevices.exception.ReportSaveException;
import ru.urfu.lotov.smartdevices.model.SmartDevice;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public final class DeviceReportWriter {
    private DeviceReportWriter(){
    }

    public static void save(List<SmartDevice> devices, Path path) throws ReportSaveException {
        StringBuilder report = new StringBuilder("Отчёт об устройствах\n");
        for (SmartDevice device : devices){
            report.append(device).append(", systemInfo=").append(device.getSystemInfo()).append('\n');
        }

        try {
            Files.writeString(path, report, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
        } catch (IOException exception) {
            throw new ReportSaveException("Не удалось сохранить отчёт в " + path, exception);
        }
    }
}
