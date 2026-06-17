public class ShapeDemo {

    public static void main(String[] args) {

        Shape[] shapes = {

            new Circle(5.0, "Red", true),

            new Rectangle(4.0, 6.0, "Blue", false),

            new Triangle(3.0, 4.0, 5.0, "Green", true)
        };

        printAreas(shapes);

        Shape largestShape = largest(shapes);

        System.out.println(
            "\nLargest Shape: "
            + largestShape);

        System.out.println(
            "Area = "
            + largestShape.getArea());
    }

    public static void printAreas(
            Shape[] shapes) {

        for (Shape s : shapes) {

            System.out.println(
                s.getClass().getSimpleName()
                + " Area = "
                + s.getArea());
        }
    }

    public static Shape largest(
            Shape[] shapes) {

        Shape largest = shapes[0];

        for (int i = 1;
             i < shapes.length;
             i++) {

            if (shapes[i].getArea()
                > largest.getArea()) {

                largest = shapes[i];
            }
        }

        return largest;
    }
}