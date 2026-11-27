package ru.Batrakov.task1.encapsulation;

import java.util.Objects;

public class Line2 implements Cloneable {

    private Point start;
    private Point end;

    public Line2(Point start, Point end) {
        this.start = new Point(start.getX(), start.getY());
        this.end = new Point(end.getX(), end.getY());
    }

    public Line2(int x1, int y1, int x2, int y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    public void setStart(Point start) {
        this.start = new Point(start.getX(), start.getY());
    }
    public void setEnd(Point end) {
        this.end = new Point(end.getX(), end.getY());
    }

    public void setStartCoordinates(int x, int y) {
        this.start = new Point(x, y);
    }
    public void setEndCoordinates(int x, int y) {
        this.end = new Point(x, y);
    }

    public Point getStart() {
        return new Point(this.start.getX(), this.start.getY());
    }
    public Point getEnd() {
        return new Point(this.end.getX(), this.end.getY());
    }

    public int getStartX() {
        return this.start.getX();
    }
    public int getStartY() {
        return this.start.getY();
    }

    public int getEndX() {
        return this.end.getX();
    }
    public int getEndY() {
        return this.end.getY();
    }

    public double distance() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return Math.hypot(dx, dy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Line2 other)) {
            return false;
        }
        return Objects.equals(start, other.start) && Objects.equals(end, other.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }

    @Override
    public Line2 clone() {
        try {
            Line2 cloned = (Line2) super.clone();

            cloned.start = new Point(this.start.getX(), this.start.getY());
            cloned.end = new Point(this.end.getX(), this.end.getY());

            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Клонирование не поддерживается", e);
        }
    }
}