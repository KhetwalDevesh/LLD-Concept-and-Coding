package BookMyShow2.entities;

import java.util.List;

import BookMyShow2.strategy.PaymentStrategy;

public class Booking {
    private final String id;
    private final User user;
    private final List<Seat>seats;
    private final Show show;
    private final PaymentStrategy strategy;

    public Booking(String id, User user, List<Seat>seats, Show show, PaymentStrategy strategy){
        this.id = id;
        this.user = user;
        this.seats = seats;
        this.show = show;
        this.strategy = strategy;
    }
}
