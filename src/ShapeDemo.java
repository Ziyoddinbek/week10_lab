public class ShapeDemo {

    public static Shape findLargest(Shape[] shapes) {
        Shape largest = shapes[0];

        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > largest.getArea()) {
                largest = shapes[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Green", 13),
                new Rectangle("Blue", 5, 15),
                new Triangle("Orange", 3, 4, 5),
                new Circle("White", 66),
                new Rectangle("Black", 9, 20),
                new Triangle("Purple", 6, 8, 10)
        };

        double totalArea = 0;

        System.out.println("Shape Information:");
        for (Shape shape : shapes) {
            shape.displayInfo();
            totalArea += shape.getArea();
        }

        Shape largest = findLargest(shapes);
        System.out.println("\nShape with the largest area:");
        largest.displayInfo();

        System.out.printf("%nTotal combined area of all shapes: %.2f%n", totalArea);
    }
}