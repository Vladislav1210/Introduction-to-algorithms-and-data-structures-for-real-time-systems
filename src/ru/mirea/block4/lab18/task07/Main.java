package ru.mirea.block4.lab18.task07;
import java.util.Scanner;
public class Main {
    static String getDetails(String key) throws Exception {
        if (key.isEmpty()) throw new Exception("Key set to empty string");
        return "data for " + key;
    }
    static void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            try { printDetails(sc.nextLine());  }
            catch (Exception e) { System.out.println(e.getMessage()); }
        }
    }
}
