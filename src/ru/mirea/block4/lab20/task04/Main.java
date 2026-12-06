package ru.mirea.block4.lab20.task04;
public class Main {
    static class MinMax<T extends Comparable<T>> {
        private final T[] array;
        MinMax(T[] array) { if (array.length == 0) throw new IllegalArgumentException("Empty array"); this.array = array.clone(); }
        T min() { T result = array[0]; for (T x : array) if (x.compareTo(result) < 0) result = x; return result; }
        T max() { T result = array[0]; for (T x : array) if (x.compareTo(result) > 0) result = x; return result; }
    }
    static class Calculator {
        static <A extends Number,B extends Number> double sum(A a,B b) { return a.doubleValue()+b.doubleValue(); }
        static <A extends Number,B extends Number> double multiply(A a,B b) { return a.doubleValue()*b.doubleValue(); }
        static <A extends Number,B extends Number> double divide(A a,B b) { if (b.doubleValue()==0) throw new ArithmeticException("Division by zero"); return a.doubleValue()/b.doubleValue(); }
        static <A extends Number,B extends Number> double subtraction(A a,B b) { return a.doubleValue()-b.doubleValue(); }
    }
    public static void main(String[] args) {
        var m = new MinMax<>(new Integer[]{4,1,9});
        System.out.println(m.min()+" "+m.max());
        System.out.println(Calculator.sum(2,3.5));
        System.out.println(Calculator.multiply(2,3.5));
        System.out.println(Calculator.divide(2,3.5));
        System.out.println(Calculator.subtraction(2,3.5));
    }
}
