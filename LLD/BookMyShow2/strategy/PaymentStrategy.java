package BookMyShow2.strategy;

import BookMyShow2.enums.PaymentStatus;

public interface PaymentStrategy {
    PaymentStatus pay(int amount);
}
