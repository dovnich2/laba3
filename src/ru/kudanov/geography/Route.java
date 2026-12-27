package ru.kudanov.geography;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

// Представляет маршрут между двумя городами с поиском кратчайшего пути по числу городов
public class Route {
    private City start;
    private City end;

    // Создаёт маршрут с обязательными городами начала и конца
    public Route(City start, City end) {
        this.start = Objects.requireNonNull(start, "Город начала не может быть null");
        this.end = Objects.requireNonNull(end, "Город конца не может быть null");
    }

    // Возвращает город начала маршрута
    public City getStart() {
        return start;
    }

    // Возвращает город конца маршрута
    public City getEnd() {
        return end;
    }

    // Изменяет город начала за константное время
    public void setStart(City start) {
        this.start = Objects.requireNonNull(start, "Город начала не может быть null");
    }

    // Изменяет город конца за константное время
    public void setEnd(City end) {
        this.end = Objects.requireNonNull(end, "Город конца не может быть null");
    }

    // Возвращает кратчайший маршрут или пустой массив при отсутствии пути
    public City[] getPath() {
        if (start == end) return new City[]{start};
        Deque<City> queue = new ArrayDeque<>();
        Set<City> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        Map<City, City> previous = new IdentityHashMap<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty()) {
            City current = queue.removeFirst();
            for (City next : current.getDestinations()) {
                if (visited.add(next)) {
                    previous.put(next, current);
                    if (next == end) return buildPath(previous).toArray(City[]::new);
                    queue.addLast(next);
                }
            }
        }
        return new City[0];
    }

    // Восстанавливает последовательность городов по найденным предшественникам
    private List<City> buildPath(Map<City, City> previous) {
        List<City> path = new ArrayList<>();
        City current = end;
        while (current != null) {
            path.add(current);
            if (current == start) break;
            current = previous.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    // Возвращает названия всех городов маршрута по порядку
    @Override
    public String toString() {
        City[] path = getPath();
        if (path.length == 0) return "Маршрут не найден";
        return Arrays.stream(path).map(City::getName).collect(Collectors.joining(" -> "));
    }
}
