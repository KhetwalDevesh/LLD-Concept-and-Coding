package ParkingLot2.strategy;

import ParkingLot2.models.Ticket;

public class FlatRateFeeStrategy implements FeeStrategy {
    private final double ratePerHour;
    public FlatRateFeeStrategy(double ratePerHour){
        this.ratePerHour = ratePerHour;
    }
    @Override
    public Double calculateFee(Ticket ticket){
        long duration = ticket.getExitTimestamp() - ticket.getEntryTimeStamp();
        double hours = Math.ceil((double)duration/(1000*60*6));
        return hours*ratePerHour;
    }
}
