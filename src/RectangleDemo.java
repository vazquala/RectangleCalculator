public class RectangleDemo {

    public static void main(String[] args) {

        // Agony
        Rectangle rectangle1 = new Rectangle(5, 3, "inches");
        Rectangle rectangle2 = new Rectangle(5, 4);
        Rectangle rectangle3 = new Rectangle(7, "meters");
        Rectangle rectangle4 = new Rectangle();

        // Creating Rectangles
        System.out.println("Rectangle: " + rectangle1.getId() + " created");
        System.out.println("Rectangle: " + rectangle2.getId() + " created");
        System.out.println("Rectangle: " + rectangle3.getId() + " created");
        System.out.println("Rectangle: " + rectangle4.getId() + " created");
        System.out.println();

        System.out.println("Rectangle 1: " + rectangle1.toString());
        System.out.println("Rectangle 2: " + rectangle2.toString());
        System.out.println("Rectangle 3: " + rectangle3.toString());
        System.out.println("Rectangle 4: " + rectangle4.toString());
        System.out.println();

        // Calculation Tests
        System.out.println("=== Calculation Tests ===");
        System.out.println("Rectangle " + rectangle1.getId() + " (" + rectangle1.getLength() + " x " +
                rectangle1.getWidth() + " " + rectangle1.getUnits() +"):");
        System.out.println("Area: " + rectangle1.calculateArea());
        System.out.println("Perimeter: " + rectangle1.calculatePerimeter());
        System.out.println("Diagonal: " + rectangle1.calculateDiagonal());
        System.out.println("Is Square: " + rectangle1.isSquare());
        System.out.println();

        System.out.println("Rectangle " + rectangle2.getId() + " (" + rectangle2.getLength() + " x " +
                rectangle2.getWidth() + " " + rectangle2.getUnits() +"):");
        System.out.println("Area: " + rectangle2.calculateArea());
        System.out.println("Perimeter: " + rectangle2.calculatePerimeter());
        System.out.println("Diagonal: " + rectangle2.calculateDiagonal());
        System.out.println("Is Square: " + rectangle2.isSquare());
        System.out.println();

        // Comparison Tests
        System.out.println("=== Comparison Tests ===");
        System.out.println("Is " + rectangle1.getId() + " larger than " + rectangle2.getId() + "? " +
                rectangle1.isLargerThan(rectangle2));

        System.out.println("Are " + rectangle1.getId() + " and " + rectangle2.getId() + " the same size? " +
                rectangle1.isLargerThan(rectangle2));
        System.out.println();

        // Scaling Tests
        System.out.println("=== Scaling Tests ===");
        System.out.println("Original " + rectangle3.getId() + ": " + rectangle3.getInfo());
        rectangle3.scale(2);
        System.out.println("After scaling by 2.0: " + rectangle3.getLength() + " x " + rectangle3.getWidth() +
                " " + rectangle3.getUnits());
        System.out.println("New area: " + rectangle3.calculateArea());
        System.out.println();

        // Validation Tests (I'm too far in to quit)
        System.out.println("=== Validation Tests ===");
        rectangle4.setLength(-2);
        rectangle4.setWidth(-2);
        rectangle4.scale(-2);
        System.out.println();
    }
}
