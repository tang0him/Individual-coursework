public class ShapeDemo {

    public static void main(String[] args) {

        try {

            Triangle t =
                new Triangle(
                    1,
                    2,
                    10,
                    "Red",
                    true);

        }

        catch (InvalidShapeException e) {

            System.out.println(
                "Exception Caught: "
                + e.getMessage());
        }
    }
}