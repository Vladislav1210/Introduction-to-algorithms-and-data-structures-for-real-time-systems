package ru.mirea.block5.lab23.task04;

public class ExpressionParser {
    private String source;
    private int pos;
    public TripleExpression parse(String text) {
        source = text; pos = 0;
        TripleExpression result = sum();
        skip();
        if (pos != source.length()) throw new IllegalArgumentException("Лишний символ: " + source.charAt(pos));
        return result;
    }
    private void skip() { while (pos < source.length() && Character.isWhitespace(source.charAt(pos))) pos++; }
    private boolean take(char ch) { skip(); if (pos < source.length() && source.charAt(pos) == ch) { pos++; return true; } return false; }
    private TripleExpression sum() {
        TripleExpression left = product();
        while (true) {
            if (take('+')) { TripleExpression a = left, b = product(); left = (x,y,z) -> Math.addExact(a.evaluate(x,y,z), b.evaluate(x,y,z)); }
            else if (take('-')) { TripleExpression a = left, b = product(); left = (x,y,z) -> Math.subtractExact(a.evaluate(x,y,z), b.evaluate(x,y,z)); }
            else return left;
        }
    }
    private TripleExpression product() {
        TripleExpression left = unary();
        while (true) {
            if (take('*')) { TripleExpression a = left, b = unary(); left = (x,y,z) -> Math.multiplyExact(a.evaluate(x,y,z),b.evaluate(x,y,z)); }
            else if (take('/')) { TripleExpression a = left, b = unary(); left = (x,y,z) -> divide(a.evaluate(x,y,z),b.evaluate(x,y,z)); }
            else return left;
        }
    }
    private static int divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("division by zero");
        if (a == Integer.MIN_VALUE && b == -1) throw new ArithmeticException("overflow");
        return a / b;
    }
    private TripleExpression unary() {
        skip();
        if (take('-')) {
            if (pos < source.length() && Character.isDigit(source.charAt(pos))) return number(true);
            TripleExpression a = unary(); return (x,y,z) -> Math.negateExact(a.evaluate(x,y,z));
        }
        if (take('(')) {
            TripleExpression a = sum();
            if (!take(')')) throw new IllegalArgumentException("Ожидалась )");
            return a;
        }
        skip();
        if (pos == source.length()) throw new IllegalArgumentException("Ожидался операнд");
        char c = source.charAt(pos);
        if (Character.isDigit(c)) return number(false);
        pos++;
        return switch(c) {
            case 'x' -> (x,y,z) -> x;
            case 'y' -> (x,y,z) -> y;
            case 'z' -> (x,y,z) -> z;
            default -> throw new IllegalArgumentException("Неизвестный символ: " + c);
        };
    }
    private TripleExpression number(boolean negative) {
        int start = pos;
        while (pos < source.length() && Character.isDigit(source.charAt(pos))) pos++;
        int n = Integer.parseInt((negative?"-":"")+source.substring(start,pos));
        return (x,y,z) -> n;
    }
}
