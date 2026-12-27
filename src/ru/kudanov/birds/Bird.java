package ru.kudanov.birds;

// Определяет общее поведение всех птиц
public abstract class Bird {
    private final String species;

    // Создаёт птицу с указанным названием вида
    protected Bird(String species) {
        if (species == null || species.isBlank()) throw new IllegalArgumentException("Название вида не может быть пустым");
        this.species = species;
    }

    // Запускает пение конкретного подвида птицы
    public abstract void sing();

    // Возвращает название вида птицы
    @Override
    public String toString() {
        return species;
    }
}
