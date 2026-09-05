package ParkingLot2.strategy;

import ParkingLot2.models.Ticket;

public interface FeeStrategy {
    Double calculateFee(Ticket ticket);
}
