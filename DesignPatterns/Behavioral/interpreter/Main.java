package DesignPatterns.Behavioral.interpreter;

public class Main {
    public static void main(String[] args){

        // 5 + 3
        Expression expr1 = new AddExpression(
            new NumberExpression(5),
            new NumberExpression(3)
        );
        System.out.println("5 + 3 = " + expr1.interpret());

        // 10 - 4
        Expression expr2 = new SubtractExpression(
            new NumberExpression(10),
            new NumberExpression(4)
        );
        System.out.println("10 - 4 = " + expr2.interpret());

        // (2 + 3)*4
        Expression expr3 = new MultiplyExpression(
            new AddExpression(
                new NumberExpression(2),
                new NumberExpression(3)
            ),
            new NumberExpression(4)
        );
        System.out.println("(2 + 3) * 4 = " + expr3.interpret());
    }
}
