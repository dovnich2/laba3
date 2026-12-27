package ru.kudanov.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

// Содержит метод возведения чисел из строк в степень
public final class PowerCalculator {
    // Запрещает создание экземпляров служебного класса
    private PowerCalculator() {
    }

    // Преобразует строки в целые числа и возвращает X в степени Y
    public static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }
}
