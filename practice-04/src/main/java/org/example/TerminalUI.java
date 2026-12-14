package org.example;

import org.example.calculations.Calculation;
import org.example.calculations.DistanceCalculation;
import org.example.calculations.SeriesSumCalculation;
import org.example.intlist.IntList;
import org.example.tasks.PersonalTask;
import org.example.tasks.StudyTask;
import org.example.tasks.Task;
import org.example.tasks.TaskStatus;
import org.example.tasks.WorkTask;

import java.time.LocalDate;
import java.util.Scanner;

public class TerminalUI {

    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("""

                    === Практика 4 ===
                    1. Работа с массивом (IntList)
                    2. Работа с задачами
                    3. Расчёты из практики 2
                    4. Общий вес задач
                    0. Выход""");
            Integer choice = readInt("Выберите пункт [0-4]: ", 0, 4);
            if (choice == null || choice == 0) {
                return;
            }
            switch (choice) {
                case 1 -> {
                    if (!runArrayMenu()) {
                        return;
                    }
                }
                case 2 -> {
                    if (!runTaskMenu()) {
                        return;
                    }
                }
                case 3 -> showCalculations();
                case 4 -> showTotalTaskWeight();
            }
        }
    }

    // Возвращает false, если ввод завершён.
    private boolean runArrayMenu() {
        IntList list = null;
        while (true) {
            if (list == null) {
                Integer length = readInt("Введите длину массива (0 или больше): ", 0, Integer.MAX_VALUE);
                if (length == null) {
                    return false;
                }
                list = new IntList(length);
            }

            System.out.println("""

                    === Работа с массивом ===
                    1. Записать число по индексу и показать массив
                    2. Показать длину, минимум, максимум и среднее
                    3. Создать новый массив
                    0. Вернуться в главное меню""");
            Integer choice = readInt("Выберите пункт [0-3]: ", 0, 3);
            if (choice == null) {
                return false;
            }
            switch (choice) {
                case 0 -> {
                    return true;
                }
                case 1 -> {
                    if (!writeAndPrintArray(list)) {
                        return false;
                    }
                }
                case 2 -> {
                    System.out.println("Длина массива: " + list.size());
                    if (list.size() == 0) {
                        System.out.println("Для пустого массива минимум, максимум и среднее не определены.");
                    } else {
                        System.out.println("Минимум: " + list.min());
                        System.out.println("Максимум: " + list.max());
                        System.out.println("Среднее: " + list.average());
                    }
                }
                case 3 -> list = null;
            }
        }
    }

    private boolean writeAndPrintArray(IntList list) {
        if (list.size() == 0) {
            System.out.println("В массиве нет элементов.");
            return true;
        }

        int lastIndex = list.size() - 1;
        Integer index = readInt("Введите индекс от 0 до " + lastIndex + ": ", 0, lastIndex);
        if (index == null) {
            return false;
        }
        Integer value = readInt("Введите целое число: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (value == null) {
            return false;
        }

        list.set(index, value);
        System.out.print("Массив: ");
        list.print();
        return true;
    }

    private boolean runTaskMenu() {
        while (true) {
            System.out.println("""

                    === Работа с задачами ===
                    1. Показать задачи трёх типов
                    2. Сравнить задачи
                    0. Вернуться в главное меню""");
            Integer choice = readInt("Выберите пункт [0-2]: ", 0, 2);
            if (choice == null) {
                return false;
            }
            switch (choice) {
                case 0 -> {
                    return true;
                }
                case 1 -> showTasks();
                case 2 -> compareTasks();
            }
        }
    }

    private void showTasks() {
        LocalDate dueDate = LocalDate.of(2026, 11, 1);
        Task study = new StudyTask("Алгебра", "Решить задачи", 3, dueDate,
                TaskStatus.NEW, "Математика", 4);
        Task work = new WorkTask("Отчёт", "Подготовить отчёт", 2, dueDate.plusDays(2),
                TaskStatus.IN_PROGRESS, "Учебный проект", 5);
        Task personal = new PersonalTask("Уборка", "Убраться дома", 4, dueDate.plusDays(3),
                TaskStatus.DONE, "Дом", true);

        for (Task task : new Task[]{study, work, personal}) {
            System.out.println("\ntoString(): " + task);
            System.out.println("getDescription(): " + task.getDescription());
        }
    }

    private void compareTasks() {
        LocalDate dueDate = LocalDate.of(2026, 11, 1);
        Task study = new StudyTask("Алгебра", "Решить задачи", 3, dueDate,
                TaskStatus.NEW, "Математика", 4);
        Task sameStudy = new StudyTask("Алгебра", "Решить задачи", 3, dueDate,
                TaskStatus.NEW, "Математика", 4);
        Task differentStudy = new StudyTask("Алгебра", "Решить задачи", 3, dueDate,
                TaskStatus.NEW, "Математика", 6);

        System.out.println("\nДве задачи с одинаковыми данными: equals() = " + study.equals(sameStudy));
        System.out.println("Их hashCode(): " + study.hashCode() + " и " + sameStudy.hashCode());
        System.out.println("Задачи с разным числом часов (4 и 6): equals() = " + study.equals(differentStudy));
    }

    private void showCalculations() {
        System.out.println("\n=== Расчёты из практики 2 ===");
        Calculation series = new SeriesSumCalculation(5);
        Calculation[] calculations = {
                series,
                new DistanceCalculation(0, 0, 3, 4)
        };
        for (Calculation calculation : calculations) {
            System.out.println("\ntoString(): " + calculation);
            System.out.println("Результат: " + calculation.getResultDescription());
        }

        Calculation sameSeries = new SeriesSumCalculation(5);
        System.out.println("\nДва расчёта с одинаковыми данными: equals() = " + series.equals(sameSeries));
        System.out.println("Их hashCode(): " + series.hashCode() + " и " + sameSeries.hashCode());
    }

    private void showTotalTaskWeight() {
        System.out.println("\n=== Общий вес задач ===");
        LocalDate dueDate = LocalDate.of(2026, 11, 1);
        Task[] tasks = {
                new StudyTask("Учебная 1", "Первая учебная", 3, dueDate,
                        TaskStatus.NEW, "Математика", 4),
                new StudyTask("Учебная 2", "Вторая учебная", 1, dueDate.plusDays(1),
                        TaskStatus.IN_PROGRESS, "Физика", 2),
                new WorkTask("Рабочая 1", "Первая рабочая", 2, dueDate.plusDays(2),
                        TaskStatus.DONE, "Проект A", 5),
                new WorkTask("Рабочая 2", "Вторая рабочая", 5, dueDate.plusDays(3),
                        TaskStatus.NEW, "Проект B", 1),
                new PersonalTask("Личная 1", "Первая личная", 4, dueDate.plusDays(4),
                        TaskStatus.DONE, "Дом", true),
                new PersonalTask("Личная 2", "Вторая личная", 4, dueDate.plusDays(5),
                        TaskStatus.IN_PROGRESS, "Спорт", false)
        };

        int totalWeight = 0;
        for (Task task : tasks) {
            System.out.println("\ntoString(): " + task);
            System.out.println("getDescription(): " + task.getDescription());
            totalWeight += task.getWeight();
        }
        System.out.println("\nОбщий вес задач: " + totalWeight);
    }

    private Integer readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Введите число от " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }
}
