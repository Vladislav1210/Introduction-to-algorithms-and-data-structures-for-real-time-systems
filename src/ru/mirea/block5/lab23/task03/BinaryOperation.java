package ru.mirea.block5.lab23.task03;

public abstract class BinaryOperation implements Expression {
    private final Expression left, right;
    protected BinaryOperation(Expression left, Expression right) { this.left = left; this.right = right; }
    public int evaluate(int x) { return apply(left.evaluate(x), right.evaluate(x)); }
    protected abstract int apply(int a, int b);
}
