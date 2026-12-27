package ru.kudanov.main;

// Запускает демонстрации всех задач пятого варианта
public class Main {
    // Последовательно демонстрирует задания и обрабатывает аргументы командной строки
    public static void main(String[] args) {
        System.out.println("Лабораторная работа №3, вариант 5");
        Lab3Demo.demonstrateRoads(); // Запуск задачи 1.10
        Lab3Demo.demonstrateRoute(); // Запуск задачи 2.5
        Lab3Demo.demonstrateTwoWayRoads(); // Запуск задачи 3.3
        Lab3Demo.demonstratePoint3D(); // Запуск задачи 3.5
        Lab3Demo.demonstrateBirds(); // Запуск задачи 4.3
        Lab3Demo.demonstrateMixedGraph(); // Запуск задачи 5.9
        Lab3Demo.demonstrateCityComparison(); // Запуск задачи 6.5
        demonstratePower(args); // Запуск задачи 7.3
        Lab3Demo.demonstratePointClone(); // Запуск задачи 8.4
    }

    // Демонстрирует возведение в степень с проверкой аргументов
    private static void demonstratePower(String[] args) {
        System.out.println("\n=== Задание 7, задача 3: возведение в степень ===");
        String x = "2";
        String y = "5";
        if (args.length == 2) {
            x = args[0];
            y = args[1];
        } else {
            System.out.println("Аргументы не указаны, используются значения 2 и 5");
        }
        try {
            System.out.println(x + "^" + y + " = " + PowerCalculator.power(x, y));
        } catch (NumberFormatException exception) {
            System.out.println("Ошибка: аргументы должны быть целыми числами");
        }
    }
}
