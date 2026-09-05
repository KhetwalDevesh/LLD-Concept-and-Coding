package ParkingLot2.strategy;

import java.util.List;
import java.util.Optional;

import ParkingLot2.models.ParkingFloor;
import ParkingLot2.models.ParkingSpot;
import ParkingLot2.models.Vehicle;

public class NearestFirstStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot>findSpot(List<ParkingFloor>floors, Vehicle vehicle){
        Optional<ParkingSpot>nearestSpot = Optional.empty();
        for(ParkingFloor floor: floors){
            Optional<ParkingSpot>availableSpot = floor.findAvailableSpot(vehicle);
            if(availableSpot.isPresent()){
                nearestSpot = availableSpot;
                break;
            }
        }
        return nearestSpot;
    }
}
