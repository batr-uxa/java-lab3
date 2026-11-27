package ru.Batrakov.task4.Abstract;
import ru.Batrakov.task1.encapsulation.Point;

public class Point2DAdapter implements AbstractPoint {
    private final Point point;

    public Point2DAdapter(Point point) {
        this.point = point;
    }

    @Override
    public String getDescription() {
        return point.toString(); // Вернет {x;y}
    }

    @Override
    public String toString() {
        return getDescription();
    }
}