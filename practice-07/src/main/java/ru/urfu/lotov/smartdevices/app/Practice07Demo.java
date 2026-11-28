package ru.urfu.lotov.smartdevices.app;

import ru.urfu.lotov.smartdevices.exception.DeviceStateException;
import ru.urfu.lotov.smartdevices.exception.ReportSaveException;
import ru.urfu.lotov.smartdevices.model.RobotVacuum;
import ru.urfu.lotov.smartdevices.model.SelfDrivingCar;
import ru.urfu.lotov.smartdevices.model.SmartDevice;
import ru.urfu.lotov.smartdevices.model.SmartKettle;
import ru.urfu.lotov.smartdevices.model.SystemInfo;
import ru.urfu.lotov.smartdevices.service.DeviceProcessor;
import ru.urfu.lotov.smartdevices.service.DeviceReportWriter;
import ru.urfu.lotov.smartdevices.service.DeviceSorter;

import java.time.LocalDate;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class Practice07Demo {
    public static void run(){
        System.out.println("=== smart devices ===");

        List<SmartDevice> devices = new ArrayList<>();
        devices.add(new RobotVacuum(101, 12.5, 100, 0.35, "iRobot", LocalDate.of(2021, 3, 15)));
        devices.add(new SmartKettle(202, 7.0, 60, 1.7, "Bosch", LocalDate.of(2023, 6, 1)));
        devices.add(new SmartKettle(606, 3.0, 90, 1.2, "Bosch", LocalDate.of(2026, 11, 28)));
        devices.add(new RobotVacuum(303, 9.0, 40, 0.30, "Xiaomi", LocalDate.of(2022, 9, 10)));
        devices.add(new SmartKettle(404, 15.0, 80, 1.0, "Bosch", LocalDate.of(2020, 11, 20)));
        devices.add(new SelfDrivingCar(505, 20.0, 500, 60.0, "Tesla", LocalDate.of(2026, 11, 27)));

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

        System.out.println("\n--- maintenance plan by device type ---");
        DeviceProcessor.printMaintenancePlan(devices);

        System.out.println("\n--- sort by system info ---");
        DeviceProcessor.printSortedBySystemInfo(devices);

        System.out.println("\n--- обработка неверных данных ---");
        LocalDate date = LocalDate.of(2023, 6, 1);
        showValidationError(() -> new SystemInfo(-1, date, "Bosch"));
        showValidationError(() -> new SystemInfo(1, null, "Bosch"));
        showValidationError(() -> new SystemInfo(1, date, null));
        showValidationError(() -> new SystemInfo(1, date, " "));
        showValidationError(() -> new SmartKettle(1, 1, 10, 0, "Bosch", date));
        showValidationError(() -> new RobotVacuum(1, 1, 10, 0, "iRobot", date));
        showValidationError(() -> new SmartKettle(0, 1, 10, 1, "Bosch", date));

        System.out.println("\n--- обработка ошибок состояния устройства ---");
        SmartDevice uncharged = new SmartKettle(701, 1, 0, 1, "Bosch", date);
        SmartDevice kettle = new SmartKettle(702, 1, 10, 1, "Bosch", date);
        showDeviceStateError(uncharged::turnOn);
        showDeviceStateError(kettle::tick);
        kettle.turnOn();
        showDeviceStateError(kettle::turnOn);

        System.out.println("\n--- сохранение отчёта ---");
        Path tempDirectory = Path.of(System.getProperty("java.io.tmpdir"));
        Path reportPath = tempDirectory.resolve("smart-devices-" + UUID.randomUUID() + ".txt");
        try {
            DeviceReportWriter.save(devices, reportPath);
            System.out.println("Отчёт сохранён: " + reportPath);
        } catch (ReportSaveException exception) {
            System.out.println("Ошибка: " + exception.getMessage());
        }

        try {
            // Каталог уже существует, поэтому создать файл с таким именем нельзя.
            DeviceReportWriter.save(devices, tempDirectory);
        } catch (ReportSaveException exception) {
            System.out.println("Ошибка: " + exception.getMessage());
            System.out.println("Причина: " + exception.getCause());
        }
    }

    private static void showValidationError(Runnable action){
        try {
            action.run();
            System.out.println("прошли без ошибки");
        } catch (IllegalArgumentException | NullPointerException exception) {
            System.out.println("Ошибка: " + exception.getMessage());
        }
    }

    private static void showDeviceStateError(Runnable action){
        try {
            action.run();
            System.out.println("прошли без ошибки");
        } catch (DeviceStateException exception) {
            System.out.println("Ошибка: " + exception.getMessage());
        }
    }
}
