package ru.kudanov.birds;

// Представляет воробья с фиксированным текстом пения
public class Sparrow extends Bird {
    // Создаёт воробья
    public Sparrow() {
        super("Воробей");
    }

    // Выводит пение воробья
    @Override
    public void sing() {
        System.out.println("чырык");
    }
}
