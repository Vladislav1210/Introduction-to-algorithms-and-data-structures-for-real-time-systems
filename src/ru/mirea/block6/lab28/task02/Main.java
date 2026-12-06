package ru.mirea.block6.lab28.task02;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Алексей");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Дмитрий");
        map.put("Кузнецов", "Алексей");
        map.put("Попов", "Артём");
        map.put("Васильев", "Михаил");
        map.put("Соколов", "Иван");
        map.put("Морозов", "Владислав");
        map.put("Новиков", "Александр");
        return map;
    }

    public static int getSameFirstNameCount(Map<String, String> map, String name) {
        int count = 0;
        for (String value : map.values()) if (value.equals(name)) count++;
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> map, String surname) {
        int count = 0;
        for (String key : map.keySet()) if (key.equals(surname)) count++;
        return count;
    }

    // HashMap не хранит повторяющиеся ключи, поэтому одинаковые фамилии
    // не могут образовать несколько записей при заданной структуре Map.
    public static void main(String[] args) {
        Map<String, String> map = createMap();
        if (map.size() != 10 || getSameFirstNameCount(map, "Иван") != 3 ||
            getSameFirstNameCount(map, "Алексей") != 2 ||
            getSameLastNameCount(map, "Иванов") != 1 ||
            getSameLastNameCount(map, "Неизвестный") != 0)
            throw new AssertionError("Ошибка проверки словаря");
    }
}
