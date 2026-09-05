package DesignPatterns.Behavioral.strategy;

import DesignPatterns.Behavioral.strategy.strategies.CreditCardStrategy;
import DesignPatterns.Behavioral.strategy.strategies.UPIPaymentStrategy;

public class Main {
    public static void main(String args[]){
        PaymentContext context = new PaymentContext();
        context.setStrategy(new UPIPaymentStrategy("123456789"));
        context.pay(500);

        context.setStrategy(new CreditCardStrategy("1234"));
        context.pay(1000);
    }
}
