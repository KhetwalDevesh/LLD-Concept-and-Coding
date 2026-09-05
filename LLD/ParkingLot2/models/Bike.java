package ParkingLot2.models;

import ParkingLot2.enums.VehicleSize;
import ParkingLot2.enums.VehicleType;

public class Bike extends Vehicle {
    public Bike(String licenseNumber, VehicleSize size){
        super(licenseNumber, VehicleType.BIKE, size);
    }
}
