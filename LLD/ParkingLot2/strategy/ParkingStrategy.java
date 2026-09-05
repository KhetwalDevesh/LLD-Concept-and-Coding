package ParkingLot2.strategy;

import java.util.List;
import java.util.Optional;

import ParkingLot2.models.ParkingFloor;
import ParkingLot2.models.ParkingSpot;
import ParkingLot2.models.Vehicle;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor>floors, Vehicle vehicle);
}
