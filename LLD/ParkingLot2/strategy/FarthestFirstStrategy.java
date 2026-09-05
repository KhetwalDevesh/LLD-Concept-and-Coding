package ParkingLot2.strategy;

import java.util.List;
import java.util.Optional;

import ParkingLot2.models.ParkingFloor;
import ParkingLot2.models.ParkingSpot;
import ParkingLot2.models.Vehicle;

public class FarthestFirstStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot>findSpot(List<ParkingFloor>floors, Vehicle vehicle){
        Optional<ParkingSpot>farthestSpot = Optional.empty();
        for(int i=floors.size()-1;i>=0;i--){
            ParkingFloor floor = floors.get(i);
            Optional<ParkingSpot>availableSpot = floor.findAvailableSpot(vehicle);
            if(availableSpot.isPresent()){
                farthestSpot = availableSpot;
                break;
            }
        }
        return farthestSpot;
    }
}
