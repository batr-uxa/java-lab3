package ru.Batrakov.task4.Abstract;
public class Point1D implements AbstractPoint {
    private int x;

    public Point1D(int x) {
        this.x = x;
    }

    @Override
    public String getDescription() {
        return "{" + x + "}";
    }

    @Override
    public String toString() {
        return getDescription();
    }
}