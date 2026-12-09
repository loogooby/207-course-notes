/**
 * A rectangle defined by its width and height.
 */
public final class Rectangle {

    /** The width of the rectangle. */
    private double width;

    /** The height of the rectangle. */
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(final double w, final double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area of the rectangle.
     *
     * @return the area (width multiplied by height)
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the multiplier applied to both width and height
     */
    public void scale(final double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Checks whether this rectangle has a larger area than another.
     *
     * @param other the rectangle to compare against
     * @return {@code true} if this rectangle's area is larger
     */
    public boolean isLargerThan(final Rectangle other) {
        return area() > other.area();
    }
}