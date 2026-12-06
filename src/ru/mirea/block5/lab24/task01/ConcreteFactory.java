package ru.mirea.block5.lab24.task01;

public class ConcreteFactory implements ComplexAbstractFactory {
    public Complex createComplex() { return new Complex(); }
    public Complex createComplex(double real, double imaginary) { return new Complex(real, imaginary); }
}
