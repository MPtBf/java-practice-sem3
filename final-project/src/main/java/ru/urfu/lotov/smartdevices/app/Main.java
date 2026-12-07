package ru.urfu.lotov.smartdevices.app;

import ru.urfu.lotov.smartdevices.service.DeviceStorage;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DeviceStorage storage = new DeviceStorage(Path.of("devices.json"));
        new ConsoleMenu(storage, new ConsoleInput(new Scanner(System.in))).run();
    }
}
