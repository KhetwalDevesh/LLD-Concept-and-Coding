package ParkingLot2.models;

import ParkingLot2.enums.VehicleSize;

public class ParkingSpot {
    private final String id;
    private final VehicleSize size;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSpot(String id, VehicleSize size){
        this.id = id;
        this.size = size;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public String getSpotId(){
        return id;
    }

    public VehicleSize getSpotSize(){
        return size;
    }

    public boolean isAvailable(){
        return !isOccupied;
    }

    public boolean canFitVehicle(Vehicle vehicle){
        if(isOccupied){
            return false;
        }
        return vehicle.getSize().ordinal() <= size.ordinal();
    }

    public synchronized void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public synchronized void unparkVehicle(){
        this.parkedVehicle = null;
        this.isOccupied = false;
    }
}
