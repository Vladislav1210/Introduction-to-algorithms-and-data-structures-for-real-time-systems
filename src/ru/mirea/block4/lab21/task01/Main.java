package ru.mirea.block4.lab21.task01;
import java.util.*;
public class Main {
    static <T> List<T> toList(T[] array) { return new ArrayList<>(Arrays.asList(array)); }
    public static void main(String[] args) {
        System.out.println(toList(new String[]{"a","b"}));
        System.out.println(toList(new Integer[]{1,2,3}));
    }
}
