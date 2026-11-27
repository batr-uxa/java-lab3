package ru.Batrakov.task4.Abstract;

public abstract class PointDecorator implements AbstractPoint {
    protected final AbstractPoint wrappedPoint;

    public PointDecorator(AbstractPoint wrappedPoint) {
        this.wrappedPoint = wrappedPoint;
    }

    @Override
    public String toString() {
        return getDescription();
    }
}



