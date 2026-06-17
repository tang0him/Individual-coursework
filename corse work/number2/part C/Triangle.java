public class Triangle extends Shape {
    private double a, b, c;

    // Constructor 1 — basic
    public Triangle(double a, double b, double c) {
        validate(a, b, c);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Constructor 2 — with color and filled
    public Triangle(double a, double b, double c, String color, boolean filled) {
        super(color, filled);
        validate(a, b, c);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Validation — throws InvalidShapeException for bad input
    private void validate(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0)
            throw new InvalidShapeException("All sides must be positive.");
        if (a + b <= c || a + c <= b || b + c <= a)
            throw new InvalidShapeException(
                "Triangle inequality violated: " + a + ", " + b + ", " + c);
    }

    @Override
    public double getArea() {
        double s = (a + b + c) / 2;       // Heron's formula
        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0)
            throw new InvalidShapeException(
                "Resize factor must be positive, got: " + factor);
        a *= factor;
        b *= factor;
        c *= factor;
    }

    @Override
    public String toString() {
        return super.toString() +
            String.format(", sides=[%.2f, %.2f, %.2f]", a, b, c);
    }
}