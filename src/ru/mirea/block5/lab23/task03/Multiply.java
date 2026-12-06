package ru.mirea.block5.lab23.task03;

public class Multiply extends BinaryOperation {
    public Multiply(Expression left, Expression right) { super(left, right); }
    protected int apply(int a, int b) { return a * b; }
}
