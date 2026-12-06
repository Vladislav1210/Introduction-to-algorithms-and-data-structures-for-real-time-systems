package ru.mirea.block6.lab27.task01;

public class Main {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        table.hashtabAdd("apple", "яблоко");
        table.hashtabAdd("pear", "груша");
        System.out.println("Хеш ключа apple: " + table.hashtabHash("apple"));
        System.out.println(table.hashtabLookup("apple"));
        table.hashtabDelete("apple");
        System.out.println("После удаления: " + table.hashtabLookup("apple"));
    }
}
