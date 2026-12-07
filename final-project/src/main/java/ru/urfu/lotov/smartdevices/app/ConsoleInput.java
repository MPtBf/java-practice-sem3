package ru.urfu.lotov.smartdevices.app;

import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;
    private boolean inputEnded;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            inputEnded = true;
            return null;
        }
        return scanner.nextLine().trim();
    }

    public boolean isInputEnded() {
        return inputEnded;
    }
}
