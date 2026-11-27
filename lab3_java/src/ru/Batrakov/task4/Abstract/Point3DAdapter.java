package ru.Batrakov.task4.Abstract;
import ru.Batrakov.task3.extend.Point3D;

public class Point3DAdapter implements AbstractPoint {
    private final Point3D point3D;

    public Point3DAdapter(Point3D point3D) {
        this.point3D = point3D;
    }

    @Override
    public String getDescription() {
        return point3D.toString(); // Вернет {x;y;z}
    }

    @Override
    public String toString() {
        return getDescription();
    }
}