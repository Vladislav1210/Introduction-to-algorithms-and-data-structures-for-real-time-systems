package ru.mirea.block6.lab27.task01;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

// Хеш-таблица с разрешением коллизий методом цепочек.
public class hashtab {
    private static final int CAPACITY = 16;
    private static class Entry {
        final String key;
        String value;
        Entry(String key, String value) { this.key = key; this.value = value; }
    }
    private final List<LinkedList<Entry>> table = new ArrayList<>();
    private int size;

    public hashtab() { hashtabInit(); }

    public int hashtabHash(String key) {
        return Math.floorMod(Objects.requireNonNull(key).hashCode(), CAPACITY);
    }

    public void hashtabInit() {
        table.clear();
        for (int i = 0; i < CAPACITY; i++) table.add(new LinkedList<>());
        size = 0;
    }

    public void hashtabAdd(String key, String value) {
        Objects.requireNonNull(value);
        LinkedList<Entry> bucket = table.get(hashtabHash(key));
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) { entry.value = value; return; }
        }
        bucket.add(new Entry(key, value));
        size++;
    }

    public String hashtabLookup(String key) {
        for (Entry entry : table.get(hashtabHash(key))) {
            if (entry.key.equals(key)) return entry.value;
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        var iterator = table.get(hashtabHash(key)).iterator();
        while (iterator.hasNext()) {
            if (iterator.next().key.equals(key)) {
                iterator.remove();
                size--;
                return true;
            }
        }
        return false;
    }

    public int size() { return size; }
}
