package ru.mirea.block5.lab22.task03;

import ru.mirea.block5.lab22.task01.RpnCalculator;
public class Main {
    static void check(String expression, double expected) {
        double actual = new RpnCalculator().evaluate(expression);
        if (Math.abs(actual - expected) > 1e-9) throw new AssertionError(expression);
    }
    static void invalid(String expression) {
        try { new RpnCalculator().evaluate(expression); }
        catch (IllegalArgumentException | ArithmeticException e) { return; }
        throw new AssertionError("Ошибка не обнаружена: " + expression);
    }
    public static void main(String[] args) {
        check("2 3 +", 5); check("2 3 * 4 5 * +", 26);
        check("8 2 /", 4); check("3 8 -", -5); check("-2 0.5 *", -1);
        for (String expression : new String[]{"", "1 2 + *", "1 0 /", "1 2", "abc", "+"}) invalid(expression);
        System.out.println("Все тесты пройдены");
    }
}
