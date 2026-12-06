package ru.mirea.block5.lab23.task03;

public record Variable(String name) implements Expression {
    public int evaluate(int x) { return x; }
}
