package ru.mirea.block5.lab23.task04;

public class Main {
    public static void main(String[] args) {
        try {
            TripleExpression expression = new ExpressionParser().parse(args.length == 0 ? "1000000*x*x*x*x*x/(x-1)" : String.join(" ",args));
            System.out.println("x\tf");
            for (int x=0;x<=10;x++) {
                try { System.out.println(x+"\t"+expression.evaluate(x,2,3)); }
                catch (ArithmeticException e) { System.out.println(x+"\t"+("division by zero".equals(e.getMessage())?"division by zero":"overflow")); }
            }
        } catch (IllegalArgumentException e) { System.out.println("Ошибка: "+e.getMessage()); }
    }
}
