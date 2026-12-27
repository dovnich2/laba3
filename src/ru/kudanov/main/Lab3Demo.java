package ru.kudanov.main;

import ru.kudanov.birds.Bird;
import ru.kudanov.birds.Cuckoo;
import ru.kudanov.birds.Parrot;
import ru.kudanov.birds.Sparrow;
import ru.kudanov.geography.City;
import ru.kudanov.geography.Route;
import ru.kudanov.geography.TwoWayCity;
import ru.kudanov.geometry.Point;
import ru.kudanov.geometry.Point3D;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Содержит демонстрации решений задач лабораторной работы
public final class Lab3Demo {
    // Запрещает создание экземпляров служебного класса
    private Lab3Demo() {
    }

    // Выводит заголовок текущей задачи
    private static void printTitle(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    // Демонстрирует уникальность, добавление и удаление дорог
    public static void demonstrateRoads() {
        printTitle("Задание 1, задача 10: дороги");
        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        a.addRoute(b, 5);
        a.addRoute(b, 7);
        System.out.println("После повторного добавления A -> B: " + a);
        System.out.println("Количество прямых дорог из A: " + a.getDestinations().length);
        a.addRoute(c, 3);
        System.out.println("После добавления A -> C: " + a);
        a.removeRoute(b);
        System.out.println("После удаления A -> B: " + a);
        Map<City, Integer> initialRoads = new LinkedHashMap<>();
        initialRoads.put(a, 2);
        City d = new City("D", initialRoads);
        System.out.println("Город с начальным набором дорог: " + d);
    }

    // Демонстрирует поиск маршрута F -> D на схеме из предыдущей лабораторной
    public static void demonstrateRoute() {
        printTitle("Задание 2, задача 5: маршрут F -> D");
        Map<String, City> cities = createPreviousLabGraph();
        Route route = new Route(cities.get("F"), cities.get("D"));
        System.out.println("Маршрут: " + route);
        System.out.print("Города массива маршрута: ");
        for (City city : route.getPath()) System.out.print(city.getName() + " ");
        System.out.println();
    }

    // Демонстрирует автоматическое добавление и удаление обратной дороги
    public static void demonstrateTwoWayRoads() {
        printTitle("Задание 3, задача 3: двусторонняя дорога");
        TwoWayCity a = new TwoWayCity("A");
        City b = new City("B");
        a.addRoute(b, 4);
        System.out.println(a);
        System.out.println(b);
        a.removeRoute(b);
        System.out.println("После удаления дороги:");
        System.out.println(a);
        System.out.println(b);
    }

    // Демонстрирует наследование трёхмерной точки от двумерной
    public static void demonstratePoint3D() {
        printTitle("Задание 3, задача 5: трёхмерная точка");
        Point3D point = new Point3D(4, 2, 5);
        System.out.println("Трёхмерная точка: " + point);
        point.setZ(9);
        System.out.println("После изменения Z: " + point);
    }

    // Демонстрирует полиморфное пение разных подвидов птиц
    public static void demonstrateBirds() {
        printTitle("Задание 4, задача 3: птицы");
        List<Bird> birds = List.of(new Sparrow(), new Cuckoo(), new Parrot("Привет"));
        for (Bird bird : birds) {
            System.out.println(bird + " поёт:");
            bird.sing();
        }
    }

    // Демонстрирует смешанный граф с односторонними и двусторонними дорогами
    public static void demonstrateMixedGraph() {
        printTitle("Задание 5, задача 9: городим");
        City a = new TwoWayCity("A");
        City b = new City("B");
        City c = new City("C");
        City d = new TwoWayCity("D");
        City e = new City("E");
        a.addRoute(b, 1);
        a.addRoute(c, 1);
        d.addRoute(b, 1);
        b.addRoute(c, 1);
        d.addRoute(e, 1);
        e.addRoute(c, 1);
        List.of(a, b, c, d, e).forEach(System.out::println);
    }

    // Демонстрирует симметричное сравнение обычного и двустороннего города
    public static void demonstrateCityComparison() {
        printTitle("Задание 6, задача 5: сравнение городов");
        City firstDestination = new City("C");
        City secondDestination = new City("C");
        City regular = new City("Обычный");
        City twoWay = new TwoWayCity("Двусторонний");
        regular.addRoute(firstDestination, 7);
        twoWay.addRoute(secondDestination, 7);
        System.out.println(regular);
        System.out.println(twoWay);
        System.out.println("regular.equals(twoWay): " + regular.equals(twoWay));
        System.out.println("twoWay.equals(regular): " + twoWay.equals(regular));
        regular.addRoute(firstDestination, 8);
        System.out.println("После изменения стоимости: " + regular.equals(twoWay));
    }

    // Демонстрирует независимость клона точки от оригинала
    public static void demonstratePointClone() {
        printTitle("Задание 8, задача 4: клонирование точки");
        Point original = new Point(7, 8);
        Point copy = original.clone();
        original.setX(100);
        System.out.println("Оригинал после изменения: " + original);
        System.out.println("Клон: " + copy);
        System.out.println("Это один и тот же объект: " + (original == copy));
    }

    // Создаёт схему городов из задачи 3.3 предыдущей лабораторной
    private static Map<String, City> createPreviousLabGraph() {
        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        City d = new City("D");
        City e = new City("E");
        City f = new City("F");
        a.addRoute(b, 5);
        b.addRoute(a, 5);
        a.addRoute(f, 1);
        f.addRoute(b, 1);
        b.addRoute(c, 3);
        c.addRoute(b, 3);
        f.addRoute(e, 2);
        e.addRoute(f, 2);
        a.addRoute(d, 6);
        d.addRoute(a, 6);
        d.addRoute(e, 2);
        d.addRoute(c, 4);
        c.addRoute(d, 4);
        Map<String, City> cities = new LinkedHashMap<>();
        cities.put("A", a);
        cities.put("B", b);
        cities.put("C", c);
        cities.put("D", d);
        cities.put("E", e);
        cities.put("F", f);
        return cities;
    }
}
