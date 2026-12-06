package ru.mirea.block4.lab21.task05;
import java.util.*;
public class Main {
    static class Solution {
        @SafeVarargs static <T> ArrayList<T> newArrayList(T... values) { return new ArrayList<>(Arrays.asList(values)); }
        @SafeVarargs static <T> HashSet<T> newHashSet(T... values) { return new HashSet<>(Arrays.asList(values)); }
        @SafeVarargs static <K,V> HashMap<K,V> newHashMap(Map.Entry<K,V>... values) {
            HashMap<K,V> result = new HashMap<>();
            for (var entry : values) result.put(entry.getKey(),entry.getValue());
            return result;
        }
    }
    public static void main(String[] args) {
        System.out.println(Solution.newArrayList(1,2,3));
        System.out.println(Solution.newHashSet("a","b","a"));
        System.out.println(Solution.newHashMap(Map.entry("one",1),Map.entry("two",2)));
    }
}
