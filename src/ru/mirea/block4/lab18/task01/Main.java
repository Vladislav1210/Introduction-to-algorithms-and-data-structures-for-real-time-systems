package ru.mirea.block4.lab18.task01;
public class Main {
    public static void main(String[] args) {
        try {
            int zero = 0;
            System.out.println(2 / zero);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
        System.out.println(2.0 / 0.0);
    }
}
