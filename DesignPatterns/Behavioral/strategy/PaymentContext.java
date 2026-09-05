package DesignPatterns.Behavioral.strategy;

import DesignPatterns.Behavioral.strategy.strategies.PaymentStrategy;

public class PaymentContext {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy){
        this.strategy = strategy;
    }

    public void pay(double amount){
        if(strategy == null){
            throw new IllegalStateException("Payment strategy not set");
        }
        strategy.pay(amount);
    }
}
