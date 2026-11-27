package ru.Batrakov.task1.encapsulation;

import java.util.Arrays;

public class Polyline {
    private Point[] points;

    // Пустой конструктор: ломаная без точек
    public Polyline() {
        this.points = new Point[0];
    }

    // Конструктор с массивом точек
    public Polyline(Point[] points) {
        if (points == null) {
            this.points = new Point[0];
        } else {
            this.points = Arrays.copyOf(points, points.length);
        }
    }

    public Point[] getPoints() {
        return Arrays.copyOf(points, points.length);
    }

    public void addPoints(Point[] newPoints) {
        if (newPoints == null || newPoints.length == 0) {
            return;
        }
        Point[] updated = Arrays.copyOf(this.points, this.points.length + newPoints.length);
        System.arraycopy(newPoints, 0, updated, this.points.length, newPoints.length);
        this.points = updated;
    }

    public double getLength() {
        if (points.length < 2) {
            return 0.0;
        }
        double totalLength = 0.0;
        for (int i = 0; i < points.length - 1; i++) {
            double dx = points[i + 1].getX() - points[i].getX();
            double dy = points[i + 1].getY() - points[i].getY();
            totalLength += Math.hypot(dx, dy);
        }
        return totalLength;
    }
    public void moveLastPoint(int x, int y) {
        if (points.length == 0) {
            throw new IllegalStateException("В ломаной нет точек");
        }
        Point last = points[points.length - 1];
        last.setX(x);
        last.setY(y);
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Линия [");
        for (int i = 0; i < points.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(points[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}