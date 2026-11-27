package ru.Batrakov.task4.Abstract;

public class TimedPoint extends PointDecorator {
    private final String time;

    public TimedPoint(AbstractPoint wrappedPoint, String time) {
        super(wrappedPoint);
        this.time = time;
    }

    @Override
    public String getDescription() {
        return wrappedPoint.getDescription() + ", время: " + time;
    }
}
