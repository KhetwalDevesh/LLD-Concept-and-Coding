package ParkingLot2.models;

import ParkingLot2.enums.VehicleSize;
import ParkingLot2.enums.VehicleType;

public class Truck extends Vehicle {
    public Truck(String licenseNumber, VehicleSize size){
        super(licenseNumber, VehicleType.TRUCK, size);
    }
}
