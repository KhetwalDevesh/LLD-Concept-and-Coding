package DesignPatterns.Behavioral.strategy.strategies;

public class CreditCardStrategy implements PaymentStrategy {
    public String cardNumber;

    public CreditCardStrategy(String cardNumber){
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount){
        System.out.println("Paid Rs." + amount + " via Credit Card - " + cardNumber);
    }
}
