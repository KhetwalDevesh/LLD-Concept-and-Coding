package BookMyShow2.strategy;

import BookMyShow2.enums.PaymentStatus;

public class UpiPaymentStrategy implements PaymentStrategy {
    public PaymentStatus pay(int amount){
        System.out.println("paid amount: " + amount);
        return PaymentStatus.SUCCESS;
    }
}
