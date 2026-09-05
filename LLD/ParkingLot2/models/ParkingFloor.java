package ParkingLot2.models;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingFloor {
    private final String id;
    private Map<String, ParkingSpot>spots;

    public ParkingFloor(String id){
        this.id = id;
        this.spots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getSpotId(), spot);
    }

    public synchronized Optional<ParkingSpot>findAvailableSpot(Vehicle vehicle){
        return spots.values().stream().filter(spot -> spot.isAvailable() && spot.canFitVehicle(vehicle))
        .sorted(Comparator.comparing(ParkingSpot::getSpotSize).thenComparing(ParkingSpot::getSpotId)).findFirst();
    }
}
