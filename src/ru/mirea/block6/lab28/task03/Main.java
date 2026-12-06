package ru.mirea.block6.lab28.task03;

public class Main {
    public static void main(String[] args) {
        DoubleHashTable table = new DoubleHashTable();
        table.put(1.25, "one");
        table.put(-3.5, "two");
        table.put(0.125, "three");
        table.put(2.5, "four");
        table.put(1.25, "updated");
        if (!"updated".equals(table.get(1.25)) || !"two".equals(table.get(-3.5)) ||
            table.size() != 4) throw new AssertionError();
        System.out.println("1.25: " + table.get(1.25));
        System.out.println("-3.5: " + table.get(-3.5));
        if (!table.remove(-3.5) || table.get(-3.5) != null || table.size() != 3)
            throw new AssertionError();
        System.out.println("После удаления -3.5: " + table.get(-3.5));
    }
}
