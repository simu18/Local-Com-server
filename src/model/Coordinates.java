package model;

/**
 * Represents coordinates of a LabWork.
 */
public class Coordinates {
    private double x; // Must be > -928
    private long y;

    public Coordinates(double x, long y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public long getY() { return y; }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
