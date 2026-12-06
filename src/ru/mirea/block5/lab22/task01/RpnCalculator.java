package ru.mirea.block5.lab22.task01;

import java.util.ArrayDeque;
import java.util.Deque;

public class RpnCalculator {
    public double evaluate(String expression) {
        Deque<Double> stack = new ArrayDeque<>();
        if (expression.isBlank()) throw new IllegalArgumentException("Пустое выражение");
        for (String token : expression.trim().split("\\s+")) {
            if (token.matches("[+*/-]")) {
                if (stack.size() < 2) throw new IllegalArgumentException("Невозможно выполнить POP для пустого стека");
                double b = stack.pop(), a = stack.pop();
                if (token.equals("/") && b == 0) throw new ArithmeticException("Деление на ноль");
                stack.push(switch (token) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    default -> a / b;
                });
            } else {
                double number;
                try { number = Double.parseDouble(token); }
                catch (NumberFormatException e) { throw new IllegalArgumentException("Неизвестный элемент: " + token); }
                if (!Double.isFinite(number)) throw new IllegalArgumentException("Некорректное число");
                stack.push(number);
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Лишние операнды");
        double result = stack.pop();
        if (!Double.isFinite(result)) throw new ArithmeticException("Переполнение");
        return result;
    }
}
