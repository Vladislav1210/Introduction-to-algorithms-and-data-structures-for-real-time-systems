package ru.mirea.block4.lab21.task03;
import java.util.Arrays;
public class Main {
    static class GenericArray<T> {
        private final T[] array;
        GenericArray(T[] array) { this.array = array.clone(); }
        T get(int index) { return array[index]; }
        public String toString() { return Arrays.toString(array); }
    }
    public static void main(String[] args) {
        var numbers = new GenericArray<>(new Integer[]{10,20,30});
        var longs = new GenericArray<>(new Long[]{100L,200L});
        System.out.println(numbers);
        System.out.println(longs);
        System.out.println(numbers.get(1));
    }
}
