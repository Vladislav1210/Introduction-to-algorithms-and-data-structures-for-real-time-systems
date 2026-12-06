package ru.mirea.block5.lab23.task01;

public class Main {
    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue();
        for (int i = 0; i < 10; i++) q.enqueue(i);
        if (!q.element().equals(0) || q.size() != 10) throw new AssertionError();
        for (int i = 0; i < 5; i++) if (!q.dequeue().equals(i)) throw new AssertionError();
        for(int i=10;i<20;i++) q.enqueue(i);
        for(int i=5;i<20;i++) if (!q.dequeue().equals(i)) throw new AssertionError();
        if (!q.isEmpty()) throw new AssertionError();
        q.enqueue(42); q.clear();
        if (!q.isEmpty()) throw new AssertionError();
        System.out.println("Тесты кольцевой очереди пройдены");
    }
}
