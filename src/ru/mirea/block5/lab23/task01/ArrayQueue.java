package ru.mirea.block5.lab23.task01;

import java.util.Arrays;
import java.util.NoSuchElementException;
public class ArrayQueue {
    // Инвариант: 0 <= size <= data.length, head указывает на первый элемент.
    private Object[] data = new Object[4];
    private int head, size;
    // Предусловие: value != null. Постусловие: size увеличен на 1.
    public void enqueue(Object value) {
        if (value == null) throw new NullPointerException("null");
        if (size == data.length) {
            Object[] next = new Object[data.length * 2];
            for (int i = 0; i < size; i++) next[i] = data[(head + i) % data.length];
            data = next; head = 0;
        }
        data[(head + size++) % data.length] = value;
    }
    // Предусловие: очередь непуста. Постусловие: очередь не изменяется.
    public Object element() {
        if (isEmpty()) throw new NoSuchElementException("Пустая очередь");
        return data[head];
    }
    // Предусловие: очередь непуста. Постусловие: первый элемент удалён, размер уменьшен.
    public Object dequeue() {
        Object value = element();
        data[head] = null; head = (head + 1) % data.length; size--; return value;
    }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    // Постусловие: size == 0.
    public void clear() { Arrays.fill(data, null); head = size = 0; }
}
