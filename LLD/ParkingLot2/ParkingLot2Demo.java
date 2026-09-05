package ParkingLot2;

import ParkingLot2.enums.VehicleSize;
import ParkingLot2.enums.VehicleType;
import ParkingLot2.models.Bike;
import ParkingLot2.models.Car;
import ParkingLot2.models.ParkingFloor;
import ParkingLot2.models.ParkingLot;
import ParkingLot2.models.ParkingSpot;
import ParkingLot2.models.Truck;
import ParkingLot2.strategy.BestFitStrategy;
import ParkingLot2.strategy.FlatRateFeeStrategy;

public class ParkingLot2Demo {
    // - ParkingLot
    //      - List<ParkingFloor>floors;
    //      + parkVehicle(Vehicle vehicle)
    //      + unparkVehicle(Ticket ticket)
    //      - parkingStrategy
    //      - feeStrategy
    // - Vehicle
    //      - licensePlate
    //      - size
    // - ParkingFloor
    //      - id
    //      - Map<Floor, List<ParkingSpot>>parkingSpots;
    // - ParkingSpot
    //      - id
    //      - size
    //.     - vehicle
    // - enum
    //      - BIG
    //      - MEDIUM
    //      - SMALL
    // - ParkingStrategy
    // - NearestFirstStrategy
    // - FarthestFirstStrategy
    // - BestFitStrategy
    // - Ticket
    //     - licensePlate
    //     - size
    //     - cost
    public static void main(String[] args){
    ParkingLot parkingLot = ParkingLot.getInstance();
    ParkingFloor floor1 = new ParkingFloor("F1");
    ParkingFloor floor2 = new ParkingFloor("F2");
    ParkingFloor floor3 = new ParkingFloor("F3");

    ParkingSpot spot1 = new ParkingSpot("S1F1", VehicleSize.MEDIUM);
    ParkingSpot spot2 = new ParkingSpot("S2F1", VehicleSize.SMALL);
    ParkingSpot spot3 = new ParkingSpot("S3F1", VehicleSize.MEDIUM);
    ParkingSpot spot4 = new ParkingSpot("S4F2", VehicleSize.LARGE);
    ParkingSpot spot5 = new ParkingSpot("S5F3", VehicleSize.MEDIUM);

    Bike bike1 = new Bike("B1", VehicleSize.SMALL);
    Bike bike2 = new Bike("B2", VehicleSize.SMALL);
    Car car1 = new Car("C1", VehicleSize.MEDIUM);
    Truck truck1 = new Truck("T1", VehicleSize.LARGE);

    floor1.addSpot(spot1);
    floor1.addSpot(spot2);
    floor1.addSpot(spot3);
    floor2.addSpot(spot4);
    floor3.addSpot(spot5);

    parkingLot.addFloor(floor1);
    parkingLot.addFloor(floor2);
    parkingLot.addFloor(floor3);

    parkingLot.setParkingStrategy(new BestFitStrategy());
    parkingLot.setFeeStrategy(new FlatRateFeeStrategy(10));

    parkingLot.parkVehicle(bike1);
    parkingLot.parkVehicle(bike2);
    }

}
