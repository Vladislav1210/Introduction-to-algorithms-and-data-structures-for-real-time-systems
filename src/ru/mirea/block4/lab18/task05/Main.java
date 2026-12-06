package ru.mirea.block4.lab18.task05;
public class Main {
    static String getDetails(String key) {
        if (key == null) throw new NullPointerException("null key in getDetails");
        return "data for " + key;
    }
    static void printMessage(String key) {
        try { System.out.println(getDetails(key)); }
        catch (NullPointerException e) { System.out.println(e.getMessage()); }
    }
    public static void main(String[] args) {
        printMessage("abc");
        printMessage(null);
    }
}
