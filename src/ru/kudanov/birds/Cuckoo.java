package ru.kudanov.birds;

import java.util.Objects;
import java.util.Random;

// Представляет кукушку, поющую случайное число раз от одного до десяти
public class Cuckoo extends Bird {
    private final Random random;

    // Создаёт кукушку со стандартным генератором случайных чисел
    public Cuckoo() {
        this(new Random());
    }

    // Создаёт кукушку с заданным генератором случайных чисел
    public Cuckoo(Random random) {
        super("Кукушка");
        this.random = Objects.requireNonNull(random, "Генератор не может быть null");
    }

    // Выводит от одного до десяти повторов ку-ку
    @Override
    public void sing() {
        int count = random.nextInt(10) + 1;
        System.out.println("ку-ку ".repeat(count).trim());
    }
}
