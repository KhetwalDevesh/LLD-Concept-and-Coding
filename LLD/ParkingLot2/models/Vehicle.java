package ParkingLot2.models;

import ParkingLot2.enums.VehicleSize;
import ParkingLot2.enums.VehicleType;

public abstract class Vehicle {
    public final String licenseNumber;
    private final VehicleType type;
    private final VehicleSize size;

    public Vehicle(String licenseNumber, VehicleType type, VehicleSize size){
        this.licenseNumber = licenseNumber;
        this.size = size;
        this.type = type;
    }

    public VehicleSize getSize(){
        return size;
    }
}
