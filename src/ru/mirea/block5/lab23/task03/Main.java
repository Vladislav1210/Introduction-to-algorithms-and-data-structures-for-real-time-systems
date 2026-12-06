package ru.mirea.block5.lab23.task03;

public class Main {
    public static void main(String[] args) {
        int x = args.length == 0 ? 5 : Integer.parseInt(args[0]);
        Expression v = new Variable("x");
        Expression expression = new Add(new Subtract(new Multiply(v,v),new Multiply(new Const(2),v)),new Const(1));
        System.out.println(expression.evaluate(x));
    }
}
