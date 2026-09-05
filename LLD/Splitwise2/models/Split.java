package Splitwise2.models;

public class Split {
    private final User user;
    private double amount;

    public Split(User user) {
        this.user = user;
    }

    public Split(User user, double amount) {
        this.user = user;
        this.amount = amount;
    }

    public User getUser() {
        return this.user;
    }

    public double getAmount() {
        return this.amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
