package DesignPatterns.Behavioral.visitor.shape;

public class AreaVisitor implements ShapeVisitor {
    @Override
    public void visit(Circle c){
        double area = Math.PI*c.radius*c.radius;
        System.out.printf("Circle area : %.2f%n", area);
    }

    @Override
    public void visit(Rectangle r){
        double area = r.width*r.height;
        System.out.printf("Rectangle area : %.2f%n", area);
    }

    @Override
    public void visit(Triangle t){
        double s = (t.a + t.b + t.c)/2;
        double area = Math.sqrt(s*(s-t.a)*(s-t.b)*(s-t.c));
        System.out.printf("Triangle area : %.2f%n", area);
    }
}
