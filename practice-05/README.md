# Практика 05

Пятая практика по дисциплине «Современные языки программирования»:
абстрактные классы, интерфейсы и работа с объектами через общий тип.

## Задание

[task.md](task.md)

Кратко:

- иерархия из абстрактного класса и двух конкретных наследников либо
  собственный интерфейс с двумя реализациями;
- обработка объектов через общий тип: ссылку абстрактного класса или
  интерфейса, массив либо список;
- реализация `Comparable<T>` или `Iterable<T>`;
- демонстрация запуска программы и объяснение роли абстракции.

Папки `task1`–`task4` соответствуют пунктам задания.

## Что реализовано

- `SmartDevice` — абстрактный класс с общими полями и методом `tick()`;
- `RobotVacuum` и `SmartKettle` — конкретные наследники;
- `DeviceProcessor` — обработка устройств через `List<SmartDevice>`;
- интерфейс `Comparable<SmartDevice>` — сортировка по потреблению,
  при равенстве — по серийному номеру;
- `Practice05Demo` — запуск и объяснение модели.

## Структура

```text
practice-05/
├── pom.xml
├── README.md
├── task.md
└── src/
    ├── main/
    │   ├── java/org/example/
    │   │   ├── Main.java
    │   │   ├── task1/
    │   │   │   ├── SmartDevice.java
    │   │   │   ├── RobotVacuum.java
    │   │   │   └── SmartKettle.java
    │   │   ├── task2/
    │   │   │   └── DeviceProcessor.java
    │   │   ├── task3/
    │   │   │   └── DeviceSorter.java
    │   │   └── task4/
    │   │       └── Practice05Demo.java
    │   └── resources/
    └── test/
        └── java/org/example/
            ├── task1/
            ├── task2/
            ├── task3/
            └── task4/
```

## Запуск

Из папки `practice-05`:

```bash
mvn test
```
