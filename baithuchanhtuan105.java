abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    @Override
    public String toString() {
        return "Shape[color=" + color + "]";
    }
}

class Rectangle extends Shape {
    private int length;
    private int width;

    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle[length=" + length + ",width=" + width + "," + super.toString() + "]";
    }
}

class Triangle extends Shape {
    private int base;
    private int height;

    public Triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle[base=" + base + ",height=" + height + "," + super.toString() + "]";
    }
}

public class baithuchanhtuan105 {
    public static void main(String[] args) {
        Shape rect = new Rectangle("Red", 4, 5);
        System.out.println(rect);
        System.out.println("Area: " + rect.getArea());

        System.out.println("--------------------");

        Shape tri = new Triangle("Blue", 4, 5);
        System.out.println(tri);
        System.out.println("Area: " + tri.getArea());
    }
}