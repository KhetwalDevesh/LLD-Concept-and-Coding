package LLD.ParkingLot;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;

enum VehicleSize {
    SMALL,
    MEDIUM,
    LARGE
}

abstract class Vehicle{
    String licenseNumber;
    String type;
    VehicleSize size;
    Vehicle(String licenseNumber, String type, VehicleSize size){
        this.licenseNumber = licenseNumber;
        this.type = type;
        this.size = size;
    }
}

class Bike extends Vehicle{
    public Bike(String licenseNumber){
        super(licenseNumber, "BIKE", VehicleSize.SMALL);
    }
}

class Car extends Vehicle{
    public Car(String licenseNumber){
        super(licenseNumber, "CAR", VehicleSize.MEDIUM);
    }
}

class Truck extends Vehicle{
    public Truck(String licenseNumber){
        super(licenseNumber, "TRUCK", VehicleSize.LARGE);
    }
}

class ParkingSpot{
    private String id;
    private VehicleSize size;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    ParkingSpot(String id, VehicleSize size){
        this.id = id;
        this.size = size;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public String getSpotId(){
        return this.id;
    }

    public VehicleSize getSpotSize(){
        return this.size;
    }

    public boolean isAvailable(){
        return !isOccupied;
    };

    public boolean canFitVehicle(Vehicle vehicle){
        if(isOccupied){
            return false;
        }
        return this.size.ordinal() >= vehicle.size.ordinal();
    };

    public synchronized void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        isOccupied = true;
    }

    public synchronized void unparkVehicle(){
        this.parkedVehicle = null;
        isOccupied = false;
    };
}

class ParkingFloor{
    private int floorNumber;
    private Map<String, ParkingSpot>spots;

    public ParkingFloor(int floorNumber){
        this.floorNumber = floorNumber;
        this.spots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getSpotId(), spot);
    }

    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle){
        return spots.values().stream().filter(spot -> spot.isAvailable() && spot.canFitVehicle(vehicle))
        .sorted(Comparator.comparing(ParkingSpot::getSpotSize).thenComparing(ParkingSpot::getSpotId))
        .findFirst();
    }

    public void displayAvailability(){
        System.out.printf("---Floor %d availability---\n", floorNumber);
        Map<VehicleSize, Long>availableCounts = spots.values().stream().filter(slot -> slot.isAvailable()).collect(Collectors.groupingBy(ParkingSpot::getSpotSize, Collectors.counting()));
        for(VehicleSize size: VehicleSize.values()){
            System.out.printf("%s size, %d spots\n", size, availableCounts.getOrDefault(size, 0L));
        }
    }
}

interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor>floors, Vehicle vehicle);
}

class BestFitStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor>floors, Vehicle vehicle) {
        Optional<ParkingSpot>bestSpot = Optional.empty();
        for(ParkingFloor floor: floors){
            Optional<ParkingSpot>availableSpot = floor.findAvailableSpot(vehicle);
            if(availableSpot.isPresent()){
                if(bestSpot.isEmpty()){
                    bestSpot = availableSpot;
                } else if(availableSpot.get().getSpotSize().ordinal() < bestSpot.get().getSpotSize().ordinal()){
                    bestSpot = availableSpot;
                }
            }
        }
        return bestSpot;
    }
}

class NearestFirstStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor>floors, Vehicle vehicle){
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

class FarthestFirstStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor>floors, Vehicle vehicle){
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

class ParkingTicket{
    String id;
    ParkingSpot bookedSpot;
    Vehicle vehicle;
    long entryTimestamp;
    long exitTimestamp;

    public ParkingTicket(Vehicle vehicle, ParkingSpot bookedSpot){
        this.id = UUID.randomUUID().toString();
        this.bookedSpot = bookedSpot;
        this.vehicle = vehicle;
        this.entryTimestamp = new Date().getTime();
    }

    public void setExitTimeStamp(){
        this.exitTimestamp = new Date().getTime();
    }
}

interface FeeStrategy{
    Double calculateFee(ParkingTicket ticket);
}

class VehicleBasedFeeStrategy implements FeeStrategy {
    Map<VehicleSize, Double>HOURLY_RATES = Map.of(
        VehicleSize.SMALL , 10.0,
        VehicleSize.MEDIUM , 20.0,
        VehicleSize.LARGE , 30.0
    );

    @Override
    public Double calculateFee(ParkingTicket ticket){
        long duration = ticket.exitTimestamp - ticket.entryTimestamp;
        double hours = Math.ceil((double) duration / (1000 * 60 * 60));  // Cast to double!
        if (hours < 1) hours = 1;  // Minimum 1 hour charge
        return HOURLY_RATES.get(ticket.vehicle.size) * hours;
    }
}

class FlatRateFeeStrategy implements FeeStrategy {
    Double RATE_PER_HOUR;
    FlatRateFeeStrategy(Double ratePerHour){
        RATE_PER_HOUR = ratePerHour;
    }

    @Override
    public Double calculateFee(ParkingTicket ticket){
        long duration = ticket.exitTimestamp - ticket.entryTimestamp;
        double hours = Math.ceil((double)duration/(1000*60*60));
        return hours*duration;
    }
}

class ParkingLot {
    private static ParkingLot instance;
    List<ParkingFloor>floors = new ArrayList<>();
    Map<String, ParkingTicket>activeTickets;
    ParkingStrategy parkingStrategy;
    FeeStrategy feeStrategy;

    private ParkingLot(){
        this.feeStrategy = new FlatRateFeeStrategy(10.0);
        this.parkingStrategy = new BestFitStrategy();
        this.activeTickets = new HashMap<>();
    }

    public static ParkingLot getInstance(){
        if(instance==null){
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor){
        floors.add(floor);
    }

    public void setFeeStrategy(FeeStrategy feeStrategy){
        this.feeStrategy = feeStrategy;
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy){
        this.parkingStrategy = parkingStrategy;
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSpot> availableSpot = parkingStrategy.findSpot(floors, vehicle);
        if(availableSpot.isPresent()){
            ParkingSpot parkingSpot = availableSpot.get();
            parkingSpot.parkVehicle(vehicle);
            ParkingTicket parkingTicket = new ParkingTicket(vehicle, parkingSpot);
            activeTickets.put(vehicle.licenseNumber, parkingTicket);
            System.out.printf("%s parked at %s. Ticket: %s\n", vehicle.licenseNumber, parkingSpot.getSpotId(), parkingTicket);
            return Optional.of(parkingTicket);
        }
        System.out.println("No available spot for " + vehicle.licenseNumber);
        return Optional.empty();
    }

    public Optional<Double> unparkVehicle(String licenseNumber){
        ParkingTicket ticket = activeTickets.remove(licenseNumber);
        if(ticket == null){
            System.out.println("Ticket not found");
            return Optional.empty();
        }
        ticket.bookedSpot.unparkVehicle();  // Free the spot!
        ticket.setExitTimeStamp();
        Double parkingFee = feeStrategy.calculateFee(ticket);
        return Optional.of(parkingFee);
    }
}

public class ParkingLotDemo {

    public static void main(String[] args){
        ParkingLot parkingLot = ParkingLot.getInstance();

        // 1. Initialize the parking lot with floors and spots
        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(new ParkingSpot("F1-S1", VehicleSize.SMALL));
        floor1.addSpot(new ParkingSpot("F1-S2", VehicleSize.MEDIUM));
        floor1.addSpot(new ParkingSpot("F1-S3", VehicleSize.LARGE));

        ParkingFloor floor2 = new ParkingFloor(2);
        floor2.addSpot(new ParkingSpot("F2-S1", VehicleSize.SMALL));
        floor2.addSpot(new ParkingSpot("F2-S2", VehicleSize.MEDIUM));
        floor2.addSpot(new ParkingSpot("F2-S3", VehicleSize.MEDIUM));
        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        // 2. Set parking strategy
        parkingLot.setParkingStrategy(new BestFitStrategy());

        // 3. Set fee strategy
        parkingLot.setFeeStrategy(new VehicleBasedFeeStrategy());

        // 4. Simulate vehicle entries
        floor1.displayAvailability();
        floor2.displayAvailability();

        Vehicle bike1 = new Bike("B-1");
        Vehicle car1 = new Car("C-1");
        Vehicle truck1 = new Truck("T-1");

        Optional<ParkingTicket>ticket1 = parkingLot.parkVehicle(bike1);
        Optional<ParkingTicket>ticket2 = parkingLot.parkVehicle(car1);
        Optional<ParkingTicket>ticket3 = parkingLot.parkVehicle(truck1);

        // 5. Check Parking Spot availability
        floor1.displayAvailability();
        floor2.displayAvailability();

        // Simulate failed parking for Truck
        Vehicle truck2 = new Truck("T-2");
        Optional<ParkingTicket>ticket4 = parkingLot.parkVehicle(truck2);

        // Should be parked at Floor 2
        Vehicle car2 = new Car("C-2");
        Optional<ParkingTicket>ticket5 = parkingLot.parkVehicle(car2);

        // Check availablity
        floor1.displayAvailability();
        floor2.displayAvailability();

        if(ticket5.isPresent()){
            Optional<Double>parkedFee = parkingLot.unparkVehicle(car2.licenseNumber);
            parkedFee.ifPresent(fee -> System.out.printf("Vehicle %s got unparked, parkingFee for Vehicle : %.2f\n", car2.licenseNumber, fee));
        }

        // Check availablity after 1 car leaves
        floor1.displayAvailability();
        floor2.displayAvailability();
    }
}
