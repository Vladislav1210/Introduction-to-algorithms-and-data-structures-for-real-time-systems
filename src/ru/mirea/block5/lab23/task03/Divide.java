package ru.mirea.block5.lab23.task03;

public class Divide extends BinaryOperation {
    public Divide(Expression left, Expression right) { super(left, right); }
    protected int apply(int a, int b) { return a / b; }
}
