package ru.mirea.block6.lab28.task01;

import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>(List.of("Груша", "Яблоко", "Банан", "Апельсин"));
        TreeSet<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("HashSet: " + hashSet);
        System.out.println("TreeSet: " + treeSet);
    }
}
