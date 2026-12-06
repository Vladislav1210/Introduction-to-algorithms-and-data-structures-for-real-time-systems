package ru.mirea.block6.lab27.task04;

import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // TreeSet хранит элементы в порядке приоритета, меньший номер — выше приоритет.
        TreeSet<Integer> queue = new TreeSet<>();
        for (int value : new int[]{8, 3, 10, 1, 7, 4, 9, 2, 6, 5}) queue.add(value);
        System.out.println("Очередь: " + queue);
        for (int i = 0; i < 3; i++) System.out.println("Извлечено: " + queue.pollFirst());
        System.out.println("Осталось: " + queue);
    }
}
