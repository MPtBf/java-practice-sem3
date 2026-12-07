package ru.urfu.lotov.smartdevices.app;

import ru.urfu.lotov.smartdevices.exception.DeviceStateException;
import ru.urfu.lotov.smartdevices.exception.ReportSaveException;
import ru.urfu.lotov.smartdevices.model.DeviceType;
import ru.urfu.lotov.smartdevices.model.RobotVacuum;
import ru.urfu.lotov.smartdevices.model.SelfDrivingCar;
import ru.urfu.lotov.smartdevices.model.SmartDevice;
import ru.urfu.lotov.smartdevices.model.SmartKettle;
import ru.urfu.lotov.smartdevices.service.DeviceProcessor;
import ru.urfu.lotov.smartdevices.service.DeviceReportWriter;
import ru.urfu.lotov.smartdevices.service.DeviceSorter;
import ru.urfu.lotov.smartdevices.service.DeviceStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ConsoleMenu {
    private final DeviceStorage storage;
    private final ConsoleInput input;
    private List<SmartDevice> devices;

    public ConsoleMenu(DeviceStorage storage, ConsoleInput input) {
        this.storage = storage;
        this.input = input;
    }

    public void run() {
        try {
            devices = storage.load();
            runMenu();
        } catch (IOException exception) {
            System.out.println("Ошибка чтения каталога: " + exception.getMessage());
        }
    }

    private void runMenu() {
        while (true) {
            System.out.println("\n1. Показать устройства");
            System.out.println("2. Добавить устройство");
            System.out.println("3. Сохранить отчёт");
            System.out.println("4. Включить устройство");
            System.out.println("5. Выключить устройство");
            System.out.println("6. Выполнить шаг работы включённых устройств");
            System.out.println("7. Показать устройства по расходу энергии");
            System.out.println("8. Показать план обслуживания");
            System.out.println("9. Показать устройства по паспортным данным");
            System.out.println("0. Выход");
            String choice = input.readLine("Выберите пункт: ");
            if (choice == null) {
                System.out.println("\nВвод завершён.");
                return;
            }
            switch (choice) {
                case "1" -> showDevices();
                case "2" -> addDevice();
                case "3" -> saveReport();
                case "4" -> changeState(true);
                case "5" -> changeState(false);
                case "6" -> tickDevices();
                case "7" -> showSortedByPower();
                case "8" -> DeviceProcessor.printMaintenancePlan(devices);
                case "9" -> DeviceProcessor.printSortedBySystemInfo(devices);
                case "0" -> { return; }
                default -> System.out.println("Неизвестный пункт меню.");
            }
            if (input.isInputEnded()) {
                System.out.println("\nВвод завершён.");
                return;
            }
        }
    }

    private void showDevices() {
        if (devices.isEmpty()) {
            System.out.println("Каталог пуст.");
        } else {
            DeviceProcessor.printAll(devices);
            System.out.println("Общий расход энергии: " + DeviceProcessor.totalPowerUse(devices));
        }
    }

    private void addDevice() {
        try {
            DeviceType type = readDeviceType();
            if (type == null) {
                return;
            }
            String serialInput = input.readLine("Серийный номер: ");
            if (serialInput == null) {
                return;
            }
            int serialNumber = Integer.parseInt(serialInput);
            if (devices.stream().anyMatch(device -> device.getSerialNumber() == serialNumber)) {
                throw new IllegalArgumentException("Устройство с таким номером уже существует");
            }
            String powerInput = input.readLine("Расход энергии: ");
            if (powerInput == null) {
                return;
            }
            double powerUse = Double.parseDouble(powerInput);
            String chargeInput = input.readLine("Заряд: ");
            if (chargeInput == null) {
                return;
            }
            double charge = Double.parseDouble(chargeInput);
            String parameterPrompt = switch (type) {
                case SMART_KETTLE -> "Объём: ";
                case ROBOT_VACUUM -> "Ширина уборки: ";
                case SELF_DRIVING_CAR -> "Скорость: ";
            };
            String parameterInput = input.readLine(parameterPrompt);
            if (parameterInput == null) {
                return;
            }
            double parameter = Double.parseDouble(parameterInput);
            String manufacturer = input.readLine("Производитель: ");
            if (manufacturer == null) {
                return;
            }
            String dateInput = input.readLine("Дата выпуска (гггг-мм-дд): ");
            if (dateInput == null) {
                return;
            }
            LocalDate date = LocalDate.parse(dateInput);
            SmartDevice device = switch (type) {
                case SMART_KETTLE -> new SmartKettle(serialNumber, powerUse, charge, parameter, manufacturer, date);
                case ROBOT_VACUUM -> new RobotVacuum(serialNumber, powerUse, charge, parameter, manufacturer, date);
                case SELF_DRIVING_CAR -> new SelfDrivingCar(serialNumber, powerUse, charge, parameter, manufacturer, date);
            };
            List<SmartDevice> updated = new ArrayList<>(devices);
            updated.add(device);
            storage.save(updated);
            devices = updated;
            System.out.println("Устройство добавлено.");
        } catch (DateTimeParseException exception) {
            System.out.println("Некорректная дата. Используйте формат гггг-мм-дд.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Некорректные данные: " + exception.getMessage());
        } catch (IOException exception) {
            System.out.println("Ошибка сохранения каталога: " + exception.getMessage());
        }
    }

    private DeviceType readDeviceType() {
        System.out.println("1. Умный чайник\n2. Робот-пылесос\n3. Беспилотный автомобиль");
        String type = input.readLine("Тип устройства: ");
        if (type == null) {
            return null;
        }
        return switch (type) {
            case "1" -> DeviceType.SMART_KETTLE;
            case "2" -> DeviceType.ROBOT_VACUUM;
            case "3" -> DeviceType.SELF_DRIVING_CAR;
            default -> throw new IllegalArgumentException("Неизвестный тип устройства");
        };
    }

    private void changeState(boolean turnOn) {
        try {
            String serialInput = input.readLine("Серийный номер: ");
            if (serialInput == null) {
                return;
            }
            int serialNumber = Integer.parseInt(serialInput);
            SmartDevice device = devices.stream()
                    .filter(item -> item.getSerialNumber() == serialNumber)
                    .findFirst().orElseThrow(() -> new IllegalArgumentException("Устройство не найдено"));
            if (turnOn) {
                device.turnOn();
            } else {
                device.turnOff();
            }
            System.out.println(turnOn ? "Устройство включено." : "Устройство выключено.");
        } catch (IllegalArgumentException | DeviceStateException exception) {
            System.out.println("Ошибка: " + exception.getMessage());
        }
    }

    private void tickDevices() {
        DeviceProcessor.tickAll(devices);
        try {
            storage.save(devices);
            System.out.println("Шаг работы выполнен.");
        } catch (IOException exception) {
            System.out.println("Шаг выполнен, но сохранить каталог не удалось: " + exception.getMessage());
        }
    }

    private void showSortedByPower() {
        List<SmartDevice> sorted = new ArrayList<>(devices);
        DeviceSorter.sortByPowerUse(sorted);
        DeviceProcessor.printAll(sorted);
    }

    private void saveReport() {
        try {
            DeviceReportWriter.save(devices, Path.of("devices-report.txt"));
            System.out.println("Отчёт сохранён в devices-report.txt.");
        } catch (ReportSaveException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
