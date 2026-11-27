package ru.Batrakov.main;

public class DoubleVal implements NumericValue {
    private final double value;

    public DoubleVal(double value) {
        this.value = value;
    }

    @Override
    public double toDouble() {
        return value;
    }
}