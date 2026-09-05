package DesignPatterns.Behavioral.visitor.shape;

public interface Shape {
    void accept(ShapeVisitor visitor);
}
