package ru.mirea.block5.lab23.task02;

import java.util.NoSuchElementException;
import java.util.Objects;
public abstract class AbstractQueue implements Queue {
    protected int size;
    public final void enqueue(Object value) { insert(Objects.requireNonNull(value)); size++; }
    protected abstract void insert(Object value);
    protected abstract Object first();
    protected abstract void remove();
    public Object element() {
        if (isEmpty()) throw new NoSuchElementException("Пустая очередь");
        return first();
    }
    public Object dequeue() { Object value = element(); remove(); size--; return value; }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public void clear() { while (!isEmpty()) dequeue(); }
}
