package ParkingLot2.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import ParkingLot2.strategy.BestFitStrategy;
import ParkingLot2.strategy.FeeStrategy;
import ParkingLot2.strategy.FlatRateFeeStrategy;
import ParkingLot2.strategy.ParkingStrategy;

public class ParkingLot {
    private List<ParkingFloor>floors;
    private  ParkingStrategy parkingStrategy;
    private  FeeStrategy feeStrategy;
    Map<String, Ticket>activeTickets;
    private static ParkingLot instance;

    public ParkingLot(){
        this.floors = new ArrayList<>();
        this.feeStrategy = new FlatRateFeeStrategy(10.0);
        this.parkingStrategy = new BestFitStrategy();
        this.activeTickets = new HashMap<>();
    }

    public static ParkingLot getInstance(){
        if(instance == null){
            synchronized (ParkingLot.class){
                if(instance == null){
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor){
        floors.add(floor);
    }

    public Optional<Ticket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSpot>spot = parkingStrategy.findSpot(floors, vehicle);
        if(spot.isPresent()){
            ParkingSpot parkingSpot = spot.get();
            parkingSpot.parkVehicle(vehicle);
            Ticket ticket = new Ticket(vehicle, parkingSpot);
            activeTickets.put(vehicle.licenseNumber, ticket);
            System.out.printf("%s parked at %s\n", vehicle.licenseNumber, parkingSpot.getSpotId());
            return Optional.of(ticket);
        }
        System.out.println("No available spot for " + vehicle.licenseNumber + "\n");
        return Optional.empty();
    }

    public Double unparkVehicle(Ticket ticket){
        ticket.setExitTimeStamp();
        Double fee = feeStrategy.calculateFee(ticket);
        return fee;
    }

    public void setFeeStrategy(FeeStrategy strategy){
        this.feeStrategy = strategy;
    }

    public void setParkingStrategy(ParkingStrategy strategy){
        this.parkingStrategy = strategy;
    }
}
