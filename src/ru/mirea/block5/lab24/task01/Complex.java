package ru.mirea.block5.lab24.task01;

public record Complex(double real, double imaginary) {
    public Complex() { this(0,0); }
    public String toString() { return real + (imaginary < 0 ? " - " : " + ") + Math.abs(imaginary) + "i"; }
}
