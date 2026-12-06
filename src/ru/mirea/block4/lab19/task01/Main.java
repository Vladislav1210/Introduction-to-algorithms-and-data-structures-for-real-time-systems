package ru.mirea.block4.lab19.task01;
import java.util.Scanner;
public class Main {
    static class InvalidInnException extends Exception {
        InvalidInnException(String message) { super(message); }
    }
    static int checksum(String s, int[] weights) {
        int sum = 0;
        for (int i = 0; i < weights.length; i++) sum += (s.charAt(i) - '0') * weights[i];
        return sum % 11 % 10;
    }
    static void validate(String inn) throws InvalidInnException {
        if (!inn.matches("[0-9]{12}") ||
            checksum(inn, new int[]{7,2,4,10,3,5,9,4,6,8}) != inn.charAt(10)-'0' ||
            checksum(inn, new int[]{3,7,2,4,10,3,5,9,4,6,8}) != inn.charAt(11)-'0')
            throw new InvalidInnException("Некорректный ИНН");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ФИО: ");
        String name = sc.nextLine();
        System.out.print("ИНН: ");
        try { validate(sc.nextLine().trim()); System.out.println("Заказ принят: " + name); }
        catch (InvalidInnException e) { System.out.println(e.getMessage()); }
    }
}
