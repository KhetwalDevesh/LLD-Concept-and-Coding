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

// =====SHAPE FACTORY DEMO=====
abstract class ShapeFactory{
    public abstract Shape createShape();
    public void drawShape(){
        Shape shape = createShape();
        shape.draw();
        System.out.println("area: " + shape.getArea());
        System.out.println("type: " + shape.getType());
    }
}

// Concrete creator 1
class RectangleFactory extends ShapeFactory{
    private double length;
    private double width;

    public RectangleFactory(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public Shape createShape(){
        return new Rectangle(length, width);
    }
}

// Concrete creator 2
class SquareFactory extends ShapeFactory{
    private double side;

    public SquareFactory(double side){
        this.side = side;
    }

    @Override
    public Shape createShape(){
        return new Square(side);
    }
}

// Concrete creator 3
class CircleFactory extends ShapeFactory{
    private double radius;

    public CircleFactory(double radius){
        this.radius = radius;
    }

    @Override
    public Shape createShape(){
        return new Circle(radius);
    }
}

public class ShapeFactoryDemo{
    public static void main(String[] args){
        // Client works with factory abstraction, not concrete classes
        ShapeFactory factory;

        // Can switch factories at runtime;
        factory = new RectangleFactory(4, 6);
        factory.drawShape();

        factory = new CircleFactory(5);
        factory.drawShape();
    }
}