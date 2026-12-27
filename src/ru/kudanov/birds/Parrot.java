package ru.kudanov.birds;

import java.util.Objects;
import java.util.Random;

// Представляет попугая, поющего случайное начало заданного текста
public class Parrot extends Bird {
    private final String text;
    private final Random random;

    // Создаёт попугая с текстом и стандартным генератором случайных чисел
    public Parrot(String text) {
        this(text, new Random());
    }

    // Создаёт попугая с текстом и заданным генератором случайных чисел
    public Parrot(String text, Random random) {
        super("Попугай");
        if (text == null || text.isBlank()) throw new IllegalArgumentException("Текст попугая не может быть пустым");
        this.text = text;
        this.random = Objects.requireNonNull(random, "Генератор не может быть null");
    }

    // Выводит случайное непустое начало заданного текста
    @Override
    public void sing() {
        int length = random.nextInt(text.length()) + 1;
        System.out.println(text.substring(0, length));
    }
}
