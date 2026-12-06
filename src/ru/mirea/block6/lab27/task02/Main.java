package ru.mirea.block6.lab27.task02;

import ru.mirea.block6.lab27.task01.hashtab;

public class Main {
    public static hashtab createDictionary() {
        hashtab table = new hashtab();
        for (int i = 1; i <= 10; i++) table.hashtabAdd("key" + i, "value" + i);
        return table;
    }

    public static void main(String[] args) {
        hashtab table = createDictionary();
        if (table.size() != 10) throw new AssertionError("Ожидалось 10 записей");
        for (int i = 1; i <= 10; i++) {
            String key = "key" + i;
            String value = table.hashtabLookup(key);
            if (!("value" + i).equals(value)) throw new AssertionError(key);
            System.out.println(key + " = " + value);
        }
        // Строки Aa и BB имеют одинаковый hashCode: проверяем коллизии.
        table.hashtabAdd("Aa", "first");
        table.hashtabAdd("BB", "second");
        if (!"first".equals(table.hashtabLookup("Aa")) ||
            !"second".equals(table.hashtabLookup("BB"))) throw new AssertionError("Коллизия");
        table.hashtabAdd("Aa", "updated");
        if (!"updated".equals(table.hashtabLookup("Aa")) || table.size() != 12)
            throw new AssertionError("Обновление");
        System.out.println("Все тесты пройдены");
    }
}
