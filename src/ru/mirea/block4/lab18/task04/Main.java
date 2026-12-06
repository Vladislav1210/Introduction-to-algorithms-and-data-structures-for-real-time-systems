package ru.mirea.block4.lab18.task04;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter an integer: ");
            System.out.println(2 / Integer.parseInt(sc.next()));
        } catch (NumberFormatException e) { System.out.println("Not an integer"); } catch (ArithmeticException e) { System.out.println("Division by zero"); } finally { System.out.println("Finished"); }
    }
}
