# laba3
# Куданов Никита БАС-22 Лабораторная работа №3
  
**Вариант:** 5  

# Задание 1

## Задача 10

### Текст задачи
Изменить сущности из задачи 3.3 лабораторной №2. Между двумя городами должна быть только одна прямая дорога. Города можно создавать с начальными путями, добавлять новые дороги и удалять существующие.

### Алгоритм решения
Дороги хранятся в списке. Перед добавлением выполняется поиск по объектной идентичности города назначения: существующая дорога обновляется, поэтому дубликат не создаётся. Реализованы удаление, проверки параметров и оба конструктора.

### Реализация
```java
// Добавляет одностороннюю дорогу без изменения другого города
void addDirectRoute(City destination, int cost) {
    Objects.requireNonNull(destination, "Город назначения не может быть null");
    if (destination == this) throw new IllegalArgumentException("Город не может иметь дорогу к самому себе");
    if (cost <= 0) throw new IllegalArgumentException("Стоимость дороги должна быть положительной");
    Road existing = findRoad(destination);
    if (existing == null) roads.add(new Road(destination, cost));
    else existing.cost = cost;
}

// Удаляет прямую дорогу к указанному городу
public boolean removeRoute(City destination) {
    return removeDirectRoute(destination);
}
```

# Задание 2

## Задача 5

### Текст задачи
Разработать маршрут между двумя городами. Начало и конец обязательны и изменяются за O(1). Метод должен возвращать массив городов маршрута либо пустой массив. Найти путь из F в D на карте из задачи 3.3 лабораторной №2.

### Алгоритм решения
Применяется обход в ширину. Очередь перебирает города, карта предшественников восстанавливает путь, а `IdentityHashMap` различает объекты независимо от `equals`. Сеттеры меняют только ссылку и проверяют `null`.

### Реализация
```java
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
```
Для схемы без дороги `E → D` найден маршрут `F → B → A → D`.

# Задание 3

## Задача 3

### Текст задачи
Создать подвид города, при добавлении дороги в который одновременно создаётся обратная дорога.

### Алгоритм решения
`TwoWayCity` наследует `City`. После добавления прямой дороги у назначения вызывается `addDirectRoute`, что исключает рекурсию. При удалении убираются обе дороги.

### Реализация
```java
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
```

## Задача 5

### Текст задачи
Создать подвид точки из задачи 1.1 лабораторной №2 с координатами X, Y и Z.

### Алгоритм решения
`Point3D` наследует `Point`, передаёт X и Y в `super`, хранит Z и переопределяет строковое представление, сравнение и клонирование.

### Реализация
```java
// Создаёт трёхмерную точку с координатами X, Y и Z
public Point3D(int x, int y, int z) {
    super(x, y);
    this.z = z;
}

// Возвращает точку в формате {X;Y;Z}
@Override
public String toString() {
    return "{" + getX() + ";" + getY() + ";" + z + "}";
}
```

# Задание 4

## Задача 3

### Текст задачи
Создать корневую сущность «Птица» и подвиды: воробей выводит «чырык», кукушка повторяет «ку-ку» от 1 до 10 раз, попугай выводит случайное непустое начало заданного текста.

### Алгоритм решения
Абстрактный `Bird` содержит общее название вида и метод `sing`. Подклассы реализуют пение, а демонстрация вызывает его полиморфно через `List<Bird>`.

### Реализация
```java
// Запускает пение конкретного подвида птицы
public abstract void sing();

// Выводит от одного до десяти повторов ку-ку
@Override
public void sing() {
    int count = random.nextInt(10) + 1;
    System.out.println("ку-ку ".repeat(count).trim());
}

// Выводит случайное непустое начало заданного текста
@Override
public void sing() {
    int length = random.nextInt(text.length()) + 1;
    System.out.println(text.substring(0, length));
}
```

# Задание 5

## Задача 9

### Текст задачи
Реализовать граф по рисунку, используя одновременно односторонние и двусторонние дороги.

### Алгоритм решения
Двусторонние связи: `A ↔ B`, `A ↔ C`, `B ↔ D`, `D ↔ E`; односторонние: `B → C`, `E → C`. A и D создаются как `TwoWayCity`, остальные — как `City`.

### Реализация
```java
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
```

# Задание 6

## Задача 5

### Текст задачи
Города считаются одинаковыми при одинаковом наборе путей. Обычный и двусторонний город должны быть сравнимы.

### Алгоритм решения
Сравниваются карты `название назначения → стоимость`, без рекурсивного сравнения связанных городов. `instanceof City` обеспечивает сравнение наследников, а `hashCode` использует ту же карту.

### Реализация
```java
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
```

# Задание 7

## Задача 1

### Текст задачи
Разнести классы по логическим пакетам с именами не менее чем из трёх частей.

### Алгоритм решения
Геометрия размещена в `ru.kudanov.geometry`, города — в `ru.kudanov.geography`, птицы — в `ru.kudanov.birds`, демонстрации — в `ru.kudanov.main`.

### Реализация
```java
package ru.kudanov.geometry;
package ru.kudanov.geography;
package ru.kudanov.birds;
package ru.kudanov.main;
```

## Задача 2

### Текст задачи
Создать пакет `ru.kudanov.main` с единственной точкой входа. В нём же разместить класс с методами блока задания 5 и продемонстрировать их работу.

### Алгоритм решения
Только `Main` содержит `main`. `Lab3Demo` находится в том же пакете и содержит `demonstrateMixedGraph` для задачи 5.9, который вызывается из точки входа.

### Реализация
```java
package ru.kudanov.main;

// Запускает демонстрации всех задач пятого варианта
public class Main {
    public static void main(String[] args) {
        Lab3Demo.demonstrateMixedGraph(); // Запуск задачи 5.9
    }
}
```
В полном `main` последовательно вызываются также остальные задачи варианта.

## Задача 3

### Текст задачи
Метод принимает строки X и Y и возвращает X в степени Y с использованием `Integer.parseInt` и `Math.pow` через короткие статические имена.

### Алгоритм решения
Добавлены статические импорты. Аргументы командной строки проверяются, при их отсутствии используются 2 и 5, при нечисловом вводе выводится сообщение об ошибке.

### Реализация
```java
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

// Преобразует строки в целые числа и возвращает X в степени Y
public static double power(String x, String y) {
    return pow(parseInt(x), parseInt(y));
}
```

# Задание 8

## Задача 4

### Текст задачи
Переопределить клонирование точки так, чтобы возвращался новый объект с копиями значений полей.

### Алгоритм решения
`Point` реализует `Cloneable`. Метод `clone` вызывает `super.clone`, поэтому примитивные поля копируются в независимый объект.

### Реализация
```java
// Возвращает независимую копию точки
@Override
public Point clone() {
    try {
        return (Point) super.clone();
    } catch (CloneNotSupportedException exception) {
        throw new AssertionError(exception);
    }
}
```


