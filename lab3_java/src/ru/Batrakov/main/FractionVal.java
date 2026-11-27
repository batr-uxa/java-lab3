package ru.Batrakov.main;

public class FractionVal implements NumericValue {
    private final int numerator;
    private final int denominator;

    public FractionVal(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public double toDouble() {
        return (double) numerator / denominator;
    }
}