package ru.kudanov.geometry;

import java.util.Objects;

// Представляет изменяемую двумерную точку с поддержкой клонирования
public class Point implements Cloneable {
    private int x;
    private int y;

    // Создаёт точку с координатами X и Y
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Возвращает координату X
    public int getX() {
        return x;
    }

    // Возвращает координату Y
    public int getY() {
        return y;
    }

    // Изменяет координату X
    public void setX(int x) {
        this.x = x;
    }

    // Изменяет координату Y
    public void setY(int y) {
        this.y = y;
    }

    // Возвращает независимую копию точки
    @Override
    public Point clone() {
        try {
            return (Point) super.clone();
        } catch (CloneNotSupportedException exception) {
            throw new AssertionError(exception);
        }
    }

    // Сравнивает точки по координатам
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Point point = (Point) object;
        return x == point.x && y == point.y;
    }

    // Вычисляет хеш-код по координатам
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    // Возвращает точку в формате {X;Y}
    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
}
