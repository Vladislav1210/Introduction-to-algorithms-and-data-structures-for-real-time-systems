package ru.mirea.block5.lab23.task03;

public record Const(int value) implements Expression {
    public int evaluate(int x) { return value; }
}
