package DesignPatterns.Creational.Factory.ShapeFactory;

interface Shape{
    void draw();
    double getArea();
    String getType();
}

class Rectangle implements Shape {
    private double length;
    private double width;

    Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public void draw(){
        System.out.println("Draw Rectangle");
    }

    @Override
    public double getArea(){
        return this.length * this.width;
    }

    @Override
    public String getType(){
        return "Rectangle";
    }
}

class Square implements Shape {
    private double side;

    Square(double side){
        this.side = side;
    }

    @Override
    public void draw(){
        System.out.println("Draw Square");
    }

    @Override
    public double getArea(){
        return side*side;
    }

    @Override
    public String getType(){
        return "Square";
    }
}

class Circle implements Shape{
    private double radius;

    Circle(double radius){
        this.radius = radius;
    }

    @Override
    public void draw(){
        System.out.println("Draw Circle");
    }

    @Override
    public double getArea(){
        return 3.14*radius*radius;
    }

    @Override
    public String getType(){
        return "Circle";
    }
}

// ============================================
// FACTORY METHOD PATTERN
// ============================================

// Abstract Creator - declares the factory method
abstract class ShapeFactory {

    // Factory Method - subclasses will override this
    public abstract Shape createShape();

    // Template method that uses the factory method
    public void drawShape() {
        Shape shape = createShape();  // Factory method called here
        shape.draw();
        System.out.println("Type: " + shape.getType());
        System.out.println("Area: " + shape.getArea());
    }
}

// Concrete Creator 1
class RectangleFactory extends ShapeFactory {
    private double length;
    private double width;

    public RectangleFactory(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public Shape createShape() {
        return new Rectangle(length, width);
    }
}

// Concrete Creator 2
class SquareFactory extends ShapeFactory {
    private double side;

    public SquareFactory(double side) {
        this.side = side;
    }

    @Override
    public Shape createShape() {
        return new Square(side);
    }
}

// Concrete Creator 3
class CircleFactory extends ShapeFactory {
    private double radius;

    public CircleFactory(double radius) {
        this.radius = radius;
    }

    @Override
    public Shape createShape() {
        return new Circle(radius);
    }
}

// Client code
public class ShapeFactoryDemo {
    public static void main(String[] args) {
        // Client works with factory abstraction, not concrete classes
        ShapeFactory factory;

        // Can switch factories at runtime
        factory = new RectangleFactory(10, 5);
        factory.drawShape();
        System.out.println("---");

        factory = new SquareFactory(4);
        factory.drawShape();
        System.out.println("---");

        factory = new CircleFactory(7);
        factory.drawShape();
        System.out.println("---");

        // Polymorphism: same method call, different behavior
        ShapeFactory[] factories = {
            new RectangleFactory(3, 4),
            new SquareFactory(5),
            new CircleFactory(2)
        };

        System.out.println("Creating shapes from factory array:");
        for (ShapeFactory f : factories) {
            Shape shape = f.createShape();
            System.out.println(shape.getType() + " - Area: " + shape.getArea());
        }
    }
}
