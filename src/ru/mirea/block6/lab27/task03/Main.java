package ru.mirea.block6.lab27.task03;

import ru.mirea.block6.lab27.task01.hashtab;

public class Main {
    public static void main(String[] args) {
        hashtab table = ru.mirea.block6.lab27.task02.Main.createDictionary();
        String key = args.length == 0 ? "key5" : args[0];
        System.out.println("Поиск " + key + ": " + table.hashtabLookup(key));
        System.out.println("Удаление: " + table.hashtabDelete(key));
        System.out.println("Повторный поиск: " + table.hashtabLookup(key));
        System.out.println("Размер: " + table.size());
    }
}
