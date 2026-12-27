package ru.kudanov.geometry;

import java.util.Objects;

// Расширяет двумерную точку третьей координатой Z
public class Point3D extends Point {
    private int z;

    // Создаёт трёхмерную точку с координатами X, Y и Z
    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    // Возвращает координату Z
    public int getZ() {
        return z;
    }

    // Изменяет координату Z
    public void setZ(int z) {
        this.z = z;
    }

    // Возвращает независимую копию трёхмерной точки
    @Override
    public Point3D clone() {
        return (Point3D) super.clone();
    }

    // Сравнивает трёхмерные точки по трём координатам
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Point3D point = (Point3D) object;
        return getX() == point.getX() && getY() == point.getY() && z == point.z;
    }

    // Вычисляет хеш-код по трём координатам
    @Override
    public int hashCode() {
        return Objects.hash(getX(), getY(), z);
    }

    // Возвращает точку в формате {X;Y;Z}
    @Override
    public String toString() {
        return "{" + getX() + ";" + getY() + ";" + z + "}";
    }
}
