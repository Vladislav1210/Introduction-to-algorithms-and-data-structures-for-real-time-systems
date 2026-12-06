package ru.mirea.block4.lab18.task03;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter an integer: ");
            System.out.println(2 / Integer.parseInt(sc.next()));
        } catch (Exception e) { System.out.println(e.getClass().getSimpleName()); } 
    }
}
