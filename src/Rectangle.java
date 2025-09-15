public class Rectangle {

    // Instance Variables:
    private double length;
    private double width;
    private final String id;
    private String units;

    // Initializer Block:
    {
        int numId = (int) (Math.random() * (9999 - 1000 + 1) + 1000);
        id = String.valueOf(numId);
    }

    // Constructors:
    public Rectangle(double length, double width, String units) {
        this.length = length;
        this.width = width;
        this.units = units;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
        this.units = "units";
    }

    public Rectangle(double sideLength, String units) {
        this (sideLength, sideLength, units);
    }

    public Rectangle() {
        this.length = 1;
        this.width = 1;
        this.units = "units";
    }

    // Getters and Starters Methods:
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("Invalid length. Length should be greater than 0.");
            System.out.println("Length not Set");
        }
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("Invalid width. Width should be greater than 0.");
            System.out.println("Width not Set");
        }
    }

    public String getId() {
        return id;
    }

    public String getUnits() {
        return units;
    }

    public void setUnits(String units) {
        if (units != null && !units.isEmpty()) {
            this.units = units;
        } else {
            System.out.println("Invalid units. Units shouldn't be empty or null");
            System.out.println("Units not Set");
        }
    }

    // Calculation Methods:
    public double calculateArea() {
        return length * width;
    }

    public double calculatePerimeter() {
        return length * 2 + width * 2;
    }
    public double calculateDiagonal() {
        return Math.sqrt(Math.pow(length, 2) + Math.pow(width, 2));
    }

    public boolean isSquare() {
        return length == width;
    }

    // Comparison Methods:
    public boolean isLargerThan(Rectangle other) {
        double thisArea = calculateArea();
        double otherArea = other.calculateArea();
        return thisArea > otherArea;
    }

    public boolean isSameSize(Rectangle other) {
        double thisArea = calculateArea();
        double otherArea = other.calculateArea();
        return thisArea == otherArea;
    }

    // Utility Methods:
    public void scale(double factor) {
        if  (factor < 0) {
            System.out.println("Invalid scale factor. Factor should be greater than 0.");
        } else {
            this.length *= factor;
            this.width *= factor;
        }
    }

    public String getInfo() {
        return length + " x " + width + " " + units + ", id=" + id +
                ", area=" + calculateArea() + ", perimeter=" + calculatePerimeter();
    }

    @Override
    public String toString() {
        return "Rectangle{width=" + width + ", length=" + length + ", id=" + id + ", units=" + units + "}";
    }
}
