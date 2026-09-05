package DesignPatterns.Creational.Factory2;

public class FactoryMethod {

    public static void main(String args[]) {
        ShapeFactory rectangleFactory = new RectangleFactory(4, 6);
        Shape rectangle = rectangleFactory.createShape();
        rectangle.getArea();
    }
}

// ShapeFactory -> RectangleFactory
abstract class Shape {
    abstract void draw();

    abstract void getArea();
}

class Rectangle extends Shape {
    int length;
    int height;

    public Rectangle(int length, int height) {
        this.length = length;
        this.height = height;
    }

    void draw() {
        System.out.println("Draw Rectangle shape");
    }

    void getArea() {
        System.out.println("Area of rectangle: " + length * height);
    }

}

class Square extends Shape {
    int size;

    public Square(int size) {
        this.size = size;
    }

    void draw() {
        System.out.println("Drawn Square");
    }

    void getArea() {
        System.out.println("Area of Square: " + size * size);
    }
}

abstract class ShapeFactory {
    abstract Shape createShape();
}

class RectangleFactory extends ShapeFactory {
    int length;
    int height;

    public RectangleFactory(int length, int height) {
        this.length = length;
        this.height = height;
    }

    Shape createShape() {
        return new Rectangle(length, height);
    }
}

class SquareFactory extends ShapeFactory {
    int size;

    public SquareFactory(int size) {
        this.size = size;
    }

    Shape createShape() {
        return new Square(size);
    }
}
