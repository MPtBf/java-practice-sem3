# Практика 06

Шестая практика по дисциплине «Современные языки программирования»:
перечисления (`enum`) и записи (`record`) в проекте умных устройств.

## Задание

[task.md](task.md)

Кратко:

- найти в предметной области значения с конечным набором вариантов и
  реализовать их как `enum`;
- использовать `enum` в `switch` минимум в одном осмысленном сценарии;
- добавить в `enum` дополнительное поле;
- реализовать `record` для сущности, свойства которой не меняются;
- реализовать для записи интерфейс (например, `Comparable<T>`);
- показать запись и перечисление в рабочих сценариях проекта, а не только
  в `main`.

## Что реализовано

- `DeviceType` — перечисление типов устройств с дополнительными полями
  `displayName` и `maintenanceIntervalHours`; заменило строковое поле
  `deviceType` в `SmartDevice`;
- `SelfDrivingCar` — третий наследник `SmartDevice` с полями `speed` и
  `mileage`; запас энергии задаётся при создании объекта, как и потребление;
- `SystemInfo` — запись с полями `powerUse`, `manufacturedOn`, `manufacturer`;
  хранится в `SmartDevice` как `final`-поле, реализует `Comparable<SystemInfo>`:
  сравнение по производителю, затем по дате выпуска и потреблению;
  дата выпуска передаётся в конструктор устройства;
- `MaintenancePlanner` — `switch`-выражение по `DeviceType`, которое
  выбирает регламент обслуживания для каждого типа устройства;
- `DeviceProcessor.printMaintenancePlan` — рабочий сценарий: печать плана
  обслуживания для списка устройств;
- `DeviceProcessor.printSortedBySystemInfo` — отчёт по устройствам: стандартная
  сортировка копии списка через `SystemInfo.compareTo`, вывод типа устройства,
  серийного номера, производителя, даты выпуска и потребления;
  исходный порядок устройств не меняется;
- `Practice06Demo` — запуск и демонстрация модели.

Запись не может наследовать другой класс (её родитель — `java.lang.Record`)
и сама не допускает наследования, но может реализовывать интерфейсы.
В проекте это показано через `Comparable<SystemInfo>`.

## Структура

```text
practice-06/
├── pom.xml
├── README.md
├── task.md
└── src/
    ├── main/
    │   ├── java/org/example/
    │   │   ├── Main.java
    │   │   ├── task1/
    │   │   │   ├── DeviceType.java
    │   │   │   ├── SmartDevice.java
    │   │   │   ├── RobotVacuum.java
    │   │   │   ├── SelfDrivingCar.java
    │   │   │   ├── SmartKettle.java
    │   │   │   └── SystemInfo.java
    │   │   ├── task2/
    │   │   │   ├── DeviceProcessor.java
    │   │   │   └── MaintenancePlanner.java
    │   │   ├── task3/
    │   │   │   └── DeviceSorter.java
    │   │   └── task4/
    │   │       └── Practice06Demo.java
    │   └── resources/
    └── test/
        └── java/org/example/
            ├── task1/
            ├── task2/
            ├── task3/
            └── task4/
```

## Запуск

Из папки `practice-06`:

```bash
mvn test
```

Автоматические тесты пока не добавлены; эта команда проверяет сборку проекта.

Запуск демонстрации:

```bash
mvn compile exec:java -Dexec.mainClass=org.example.Main
```

или из IDE — класс `org.example.Main`.
