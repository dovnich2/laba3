package ru.kudanov.geography;

import java.util.Map;

// Представляет город, автоматически создающий обратную дорогу
public class TwoWayCity extends City {
    // Создаёт город с двусторонними дорогами без начального набора
    public TwoWayCity(String name) {
        super(name);
    }

    // Создаёт город с начальным набором двусторонних дорог
    public TwoWayCity(String name, Map<City, Integer> initialRoads) {
        super(name, initialRoads);
    }

    // Добавляет дорогу в оба города с одинаковой стоимостью
    @Override
    public void addRoute(City destination, int cost) {
        super.addRoute(destination, cost);
        destination.addDirectRoute(this, cost);
    }

    // Удаляет дорогу из обоих городов
    @Override
    public boolean removeRoute(City destination) {
        boolean removed = super.removeRoute(destination);
        if (removed) destination.removeDirectRoute(this);
        return removed;
    }
}
