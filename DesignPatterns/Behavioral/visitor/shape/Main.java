package DesignPatterns.Behavioral.visitor.shape;

import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Shape>shapes = List.of(
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 4, 5)
        );

        ShapeVisitor areaVisitor = new AreaVisitor();

        System.out.println("=== Area ===");
        for(Shape shape: shapes){
            shape.accept(areaVisitor);
        }
    }
}
