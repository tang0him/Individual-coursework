public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        validate(radius);
        this.radius = radius;
    }
    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        validate(radius);
        this.radius = radius;
    }

    private void validate(double r) {
        if (r <= 0) throw new InvalidShapeException(
            "Radius must be positive, got: " + r);
    }

    @Override public double getArea()      { return Math.PI * radius * radius; }
    @Override public double getPerimeter() { return 2 * Math.PI * radius; }
    @Override public void   resize(double f) {
        if (f <= 0) throw new InvalidShapeException(
            "Resize factor must be positive, got: " + f);
        radius *= f;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", radius=%.2f", radius);
    }
}