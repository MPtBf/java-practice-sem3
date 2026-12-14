package org.example;

import org.example.calculations.Calculation;
import org.example.calculations.DistanceCalculation;
import org.example.calculations.SeriesSumCalculation;
import org.example.intlist.IntList;
import org.example.tasks.PersonalTask;
import org.example.tasks.StudyTask;
import org.example.tasks.Task;
import org.example.tasks.WorkTask;

/**
 * Точка входа для демонстрации заданий практики 04.
 *
 * <p>Предметная область: учебные, рабочие и личные задачи, а также расчёты
 * из практики 02 (сумма ряда и расстояние между точками).</p>
 *
 * <p>Инкапсуляция: все поля классов закрыты ({@code private}), доступ к ним
 * выполняется через конструкторы и геттеры. Наследование: {@link StudyTask},
 * {@link WorkTask} и {@link PersonalTask} наследуют {@link Task};
 * {@link SeriesSumCalculation} и {@link DistanceCalculation} наследуют
 * {@link Calculation}. Переопределение: в наследниках переопределены
 * {@code getDescription()}, {@code getWeight()}, {@code toString()},
 * {@code equals()} и {@code hashCode()}. Полиморфизм: объекты хранятся в
 * массивах родительского типа, а общие методы вызываются в одном цикле.</p>
 */
public class Main {

    public static void main(String[] args) {
        new TerminalUI().run();
    }
}
