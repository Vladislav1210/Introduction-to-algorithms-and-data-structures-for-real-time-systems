package ru.mirea.block5.lab23.task02;

public class Main {
    public static void main(String[] args) {
        for (Queue q : new Queue[]{new LinkedQueue(), new ArrayQueue()}) {
            q.enqueue(1); q.enqueue(2); q.enqueue(3);
            if (!q.element().equals(1) || q.size()!=3) throw new AssertionError();
            while (!q.isEmpty()) System.out.println(q.dequeue());
            q.enqueue(4); q.clear();
            if (!q.isEmpty()) throw new AssertionError();
        }
    }
}
