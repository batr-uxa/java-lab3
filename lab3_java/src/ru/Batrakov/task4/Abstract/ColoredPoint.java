package ru.Batrakov.task4.Abstract;

public class ColoredPoint extends PointDecorator {
    private final String color;

    public ColoredPoint(AbstractPoint wrappedPoint, String color) {
        super(wrappedPoint);
        this.color = color;
    }

    @Override
    public String getDescription() {
        return wrappedPoint.getDescription() + ", цвет: " + color;
    }
}