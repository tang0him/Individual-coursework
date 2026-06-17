public class Rectangle extends Shape {
    private double width, height;

    public Rectangle(double width, double height) {
        validate(width, height);
        this.width = width; this.height = height;
    }
    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        validate(width, height);
        this.width = width; this.height = height;
    }

    private void validate(double w, double h) {
        if (w <= 0 || h <= 0) throw new InvalidShapeException(
            "Width and height must be positive.");
    }

    @Override public double getArea()      { return width * height; }
    @Override public double getPerimeter() { return 2 * (width + height); }
    @Override public void   resize(double f) {
        if (f <= 0) throw new InvalidShapeException("Resize factor must be positive.");
        width *= f; height *= f;
    }

    @Override
    public String toString() {
        return super.toString() +
            String.format(", width=%.2f, height=%.2f", width, height);
    }
}