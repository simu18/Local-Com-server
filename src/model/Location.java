package model;

/**
 * Represents a location with three coordinates.
 */
public class Location {
    private long x;
    private float y;
    private Float z; // Not null

    public Location(long x, float y, Float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }

    public long getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public Float getZ() {
        return z;
    }

}
