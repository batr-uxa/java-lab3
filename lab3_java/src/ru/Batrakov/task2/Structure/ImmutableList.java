package ru.Batrakov.task2.Structure;

import java.util.Arrays;

public class ImmutableList {
    private final int[] values;

    public ImmutableList(int... values) {
        if (values == null) {
            this.values = new int[0];
        } else {
            this.values = Arrays.copyOf(values, values.length);
        }
    }

    public ImmutableList(ImmutableList other) {
        if (other == null) {
            throw new IllegalArgumentException("Исходный список не может быть null");
        }
        this.values = Arrays.copyOf(other.values, other.values.length);
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= values.length) {
            throw new IndexOutOfBoundsException(
                    "Индекс " + index + " вне диапазона [0, " + (values.length - 1) + "]"
            );
        }
    }

    public int get(int index) {
        checkIndex(index);
        return values[index];
    }

    public void set(int index, int newValue) {
        checkIndex(index);
        values[index] = newValue;
    }

    public boolean isEmpty() {
        return values.length == 0;
    }

    public int size() {
        return values.length;
    }

    public int[] toArray() {
        return Arrays.copyOf(values, values.length);
    }

    @Override
    public String toString() {
        return Arrays.toString(values);
    }
}