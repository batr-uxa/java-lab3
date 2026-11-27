package ru.Batrakov.main;

public class NumberOperations {
    public static double sum(NumericValue... values) {
        double total = 0.0;
        for (NumericValue value : values) {
            total += value.toDouble();
        }
        return total;
    }
}