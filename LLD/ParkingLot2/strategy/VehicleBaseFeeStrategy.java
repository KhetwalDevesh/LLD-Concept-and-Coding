package ParkingLot2.strategy;

import java.util.Map;

import ParkingLot2.enums.VehicleSize;
import ParkingLot2.models.Ticket;

public class VehicleBaseFeeStrategy implements FeeStrategy {
    Map<VehicleSize, Double>HOURLY_RATES = Map.of(
        VehicleSize.SMALL, 10.0,
        VehicleSize.MEDIUM, 15.0,
        VehicleSize.LARGE, 20.0
    );

    @Override
    public Double calculateFee(Ticket ticket){
        long duration = ticket.getExitTimestamp() - ticket.getEntryTimeStamp();
        double hours = Math.ceil((double)(duration)/(1000*60*60));
        return hours*HOURLY_RATES.get(ticket.getVehicle().getSize());
    }
}
