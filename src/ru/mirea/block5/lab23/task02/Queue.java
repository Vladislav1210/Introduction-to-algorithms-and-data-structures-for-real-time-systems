package ru.mirea.block5.lab23.task02;

public interface Queue {
    // FIFO; null не допускается, element/dequeue требуют непустую очередь.
    void enqueue(Object value);
    Object element();
    Object dequeue();
    int size();
    boolean isEmpty();
    void clear();
}
