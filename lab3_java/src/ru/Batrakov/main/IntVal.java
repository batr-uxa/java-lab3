package ru.Batrakov.main;

public class IntVal implements NumericValue {
    private final int value;

    public IntVal(int value) {
        this.value = value;
    }

    @Override
    public double toDouble() {
        return value;
    }
}