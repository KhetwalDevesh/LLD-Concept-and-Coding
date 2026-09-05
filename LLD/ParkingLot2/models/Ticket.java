package ParkingLot2.models;

import java.util.Date;
import java.util.UUID;

public class Ticket {
    private String id;
    private final Vehicle vehicle;
    private final ParkingSpot bookedSpot;
    private long entryTimestamp;
    private long exitTimestamp;

    public Ticket(Vehicle vehicle, ParkingSpot bookedSpot){
        this.id = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.bookedSpot = bookedSpot;
        this.entryTimestamp = new Date().getTime();
    }

    public void setExitTimeStamp(){
        this.exitTimestamp = new Date().getTime();
    }

    public long getEntryTimeStamp(){
        return entryTimestamp;
    }

    public long getExitTimestamp(){
        return exitTimestamp;
    }

    public Vehicle getVehicle(){
        return vehicle;
    }
}
