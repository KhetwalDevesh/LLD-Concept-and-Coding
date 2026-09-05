package CarRentalSystem2.strategy;

public class UpiPaymentStrategy implements PaymentStrategy {
    private final String upiId;
    public UpiPaymentStrategy(String upiId){
        this.upiId = upiId;
    }

    @Override
    public boolean processPayment(double amount){
        try {
            System.out.println("Payment of " + amount + " successful.");
        return true;
        } catch (Exception e) {
            // TODO: handle exception
            return false;
        }
    }
}
