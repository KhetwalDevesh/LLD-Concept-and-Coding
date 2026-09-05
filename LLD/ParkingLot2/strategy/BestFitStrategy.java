package ParkingLot2.strategy;

import java.util.List;
import java.util.Optional;

import ParkingLot2.models.ParkingFloor;
import ParkingLot2.models.ParkingSpot;
import ParkingLot2.models.Vehicle;

public class BestFitStrategy implements ParkingStrategy{
    @Override
    public Optional<ParkingSpot>findSpot(List<ParkingFloor>floors, Vehicle vehicle){
        Optional<ParkingSpot>bestFitSpot = Optional.empty();
        for(ParkingFloor floor: floors){
            Optional<ParkingSpot>availableSpot = floor.findAvailableSpot(vehicle);
            if(bestFitSpot.isEmpty()){
                bestFitSpot = availableSpot;
            } else if(availableSpot.isPresent() && availableSpot.get().getSpotSize().ordinal() < bestFitSpot.get().getSpotSize().ordinal()){
                bestFitSpot = availableSpot;
            }
        }
        return bestFitSpot;
    }
}
