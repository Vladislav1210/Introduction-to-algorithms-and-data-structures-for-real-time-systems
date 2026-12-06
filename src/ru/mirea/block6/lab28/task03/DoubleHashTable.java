package ru.mirea.block6.lab28.task03;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class DoubleHashTable {
    private static final int CAPACITY = 16;
    private static class Entry {
        final double key;
        String value;
        Entry(double key, String value) { this.key = key; this.value = value; }
    }
    private final List<LinkedList<Entry>> table = new ArrayList<>();
    private int size;

    public DoubleHashTable() {
        for (int i = 0; i < CAPACITY; i++) table.add(new LinkedList<>());
    }

    public int hash(double key) {
        // Хешируем двоичное представление вещественного числа.
        long bits = Double.doubleToLongBits(key);
        return Math.floorMod((int) (bits ^ (bits >>> 32)), CAPACITY);
    }

    public void put(double key, String value) {
        var bucket = table.get(hash(key));
        for (Entry entry : bucket) {
            if (Double.compare(entry.key, key) == 0) { entry.value = value; return; }
        }
        bucket.add(new Entry(key, java.util.Objects.requireNonNull(value)));
        size++;
    }

    public String get(double key) {
        for (Entry entry : table.get(hash(key))) {
            if (Double.compare(entry.key, key) == 0) return entry.value;
        }
        return null;
    }

    public boolean remove(double key) {
        var iterator = table.get(hash(key)).iterator();
        while (iterator.hasNext()) {
            if (Double.compare(iterator.next().key, key) == 0) {
                iterator.remove(); size--; return true;
            }
        }
        return false;
    }

    public int size() { return size; }
}
