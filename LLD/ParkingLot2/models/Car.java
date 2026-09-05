package ParkingLot2.models;

import ParkingLot2.enums.VehicleSize;
import ParkingLot2.enums.VehicleType;

public class Car extends Vehicle {
    public Car(String licenseNumber, VehicleSize size){
        super(licenseNumber, VehicleType.CAR, size);
    }
}
