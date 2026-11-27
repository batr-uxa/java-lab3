package ru.Batrakov.task1.encapsulation;

public class Square {
    private Point topLeft;
    private int side;

    public Square(Point topLeft, int side) {
        if (topLeft == null) {
            throw new IllegalArgumentException("Точка левого верхнего угла не может быть null");
        }
        validateSide(side);
        this.topLeft = new Point(topLeft.getX(), topLeft.getY());
        this.side = side;
    }

    public Square(int x, int y, int side) {
        validateSide(side);
        this.topLeft = new Point(x, y);
        this.side = side;
    }

    private void validateSide(int side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Длина стороны должна быть положительной");
        }
    }

    public Point getTopLeft() {
        return new Point(topLeft.getX(), topLeft.getY());
    }

    public void setTopLeft(Point topLeft) {
        if (topLeft == null) {
            throw new IllegalArgumentException("Точка не может быть null");
        }
        this.topLeft = new Point(topLeft.getX(), topLeft.getY());
    }

    public int getSide() {
        return side;
    }

    public void setSide(int side) {
        validateSide(side);
        this.side = side;
    }

    public Polyline toPolyline() {
        int x = topLeft.getX();
        int y = topLeft.getY();

        Point[] corners = {
                new Point(x, y),
                new Point(x + side, y),
                new Point(x + side, y + side),
                new Point(x, y + side)
        };
        return new Polyline(corners);
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }
}