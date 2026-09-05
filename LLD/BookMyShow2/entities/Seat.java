package BookMyShow2.entities;

import BookMyShow2.enums.SeatCategory;

public class Seat {
    private final int id;
    private final SeatCategory category;

    public Seat(int id, SeatCategory category){
        this.id = id;
        this.category = category;
    }

    public int getId(){
        return id;
    }

}
