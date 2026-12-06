package ru.mirea.block5.lab23.task02;

public class ArrayQueue extends AbstractQueue {
    private final ru.mirea.block5.lab23.task01.ArrayQueue data = new ru.mirea.block5.lab23.task01.ArrayQueue();
    protected void insert(Object value) { data.enqueue(value); }
    protected Object first() { return data.element(); }
    protected void remove() { data.dequeue(); }
}
