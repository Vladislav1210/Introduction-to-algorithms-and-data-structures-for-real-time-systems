package ru.mirea.block4.lab20.task03;
import java.io.Serializable;
public class Main {
    static class Animal implements Serializable {}
    static class Triple<T extends Comparable<T>, V extends Animal & Serializable, K> {
        private final T first;
        private final V second;
        private final K third;
        Triple(T first, V second, K third) { this.first = first; this.second = second; this.third = third; }
        T getFirst() { return first; }
        V getSecond() { return second; }
        K getThird() { return third; }
        void printTypes() {
            System.out.println(first.getClass().getName());
            System.out.println(second.getClass().getName());
            System.out.println(third.getClass().getName());
        }
    }
    public static void main(String[] args) {
        var triple = new Triple<>("Java", new Animal(), 3.14);
        triple.printTypes();
    }
}
