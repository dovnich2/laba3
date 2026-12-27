package ru.kudanov.geography;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

// Представляет город с уникальными направленными дорогами и поддержкой сравнения
public class City {
    private final String name;
    private final List<Road> roads;

    // Создаёт город с названием без начальных дорог
    public City(String name) {
        this(name, null);
    }

    // Создаёт город с названием и начальным набором дорог
    public City(String name, Map<City, Integer> initialRoads) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название города не может быть пустым");
        this.name = name.trim();
        this.roads = new ArrayList<>();
        if (initialRoads != null) initialRoads.forEach(this::addRoute);
    }

    // Возвращает название города
    public String getName() {
        return name;
    }

    // Возвращает неизменяемую карту имён городов и стоимостей дорог
    public Map<String, Integer> getRoutes() {
        Map<String, Integer> result = new LinkedHashMap<>();
        roads.forEach(road -> result.put(road.destination.getName(), road.cost));
        return Collections.unmodifiableMap(result);
    }

    // Возвращает массив городов назначения в порядке добавления дорог
    public City[] getDestinations() {
        return roads.stream().map(road -> road.destination).toArray(City[]::new);
    }

    // Проверяет наличие прямой дороги к указанному городу
    public boolean hasRoute(City destination) {
        return findRoad(destination) != null;
    }

    // Добавляет дорогу или обновляет стоимость существующей дороги
    public void addRoute(City destination, int cost) {
        addDirectRoute(destination, cost);
    }

    // Удаляет прямую дорогу к указанному городу
    public boolean removeRoute(City destination) {
        return removeDirectRoute(destination);
    }

    // Добавляет одностороннюю дорогу без изменения другого города
    void addDirectRoute(City destination, int cost) {
        Objects.requireNonNull(destination, "Город назначения не может быть null");
        if (destination == this) throw new IllegalArgumentException("Город не может иметь дорогу к самому себе");
        if (cost <= 0) throw new IllegalArgumentException("Стоимость дороги должна быть положительной");
        Road existing = findRoad(destination);
        if (existing == null) roads.add(new Road(destination, cost));
        else existing.cost = cost;
    }

    // Удаляет одностороннюю дорогу без изменения другого города
    boolean removeDirectRoute(City destination) {
        Road existing = findRoad(destination);
        return existing != null && roads.remove(existing);
    }

    // Находит дорогу по объектной идентичности города назначения
    private Road findRoad(City destination) {
        if (destination == null) return null;
        for (Road road : roads) {
            if (road.destination == destination) return road;
        }
        return null;
    }

    // Сравнивает города по названиям назначений и стоимостям дорог
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof City other)) return false;
        return getRoutes().equals(other.getRoutes());
    }

    // Вычисляет хеш-код по набору дорог
    @Override
    public int hashCode() {
        return getRoutes().hashCode();
    }

    // Возвращает название города и список исходящих дорог
    @Override
    public String toString() {
        return roads.isEmpty() ? name + ": нет дорог" : name + " -> " + roads;
    }

    // Хранит город назначения и стоимость одной дороги
    private static final class Road {
        private final City destination;
        private int cost;

        // Создаёт запись о дороге
        private Road(City destination, int cost) {
            this.destination = destination;
            this.cost = cost;
        }

        // Возвращает пару название:стоимость
        @Override
        public String toString() {
            return destination.getName() + ":" + cost;
        }
    }
}
