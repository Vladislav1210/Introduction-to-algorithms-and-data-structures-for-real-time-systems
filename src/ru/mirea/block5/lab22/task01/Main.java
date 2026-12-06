package ru.mirea.block5.lab22.task01;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите ОПН через пробел (например 2 3 +):");
        if (sc.hasNextLine()) {
            try { System.out.println(new RpnCalculator().evaluate(sc.nextLine())); }
            catch (RuntimeException e) { System.out.println(e.getMessage()); }
        }
    }
}
