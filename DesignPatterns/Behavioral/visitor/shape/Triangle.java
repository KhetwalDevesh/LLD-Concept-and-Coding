package DesignPatterns.Behavioral.visitor.shape;

public class Triangle implements Shape {
    double a, b, c;
    public Triangle(double a, double b, double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public void accept(ShapeVisitor visitor){
        visitor.visit(this);
    }
}
