package BookMyShow2.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

import BookMyShow.entities.Movie;
import BookMyShow2.enums.SeatStatus;

public class Show {
    private final String id;
    private final LocalDate showDate;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final Movie movie;
    private final Map<Integer, ReentrantLock>seatLocks = new ConcurrentHashMap<>();
    private final Map<Integer, SeatStatus>seatStatusMap = new ConcurrentHashMap<>();

    public Show(String id, LocalDate showDate, LocalTime startTime, LocalTime endTime, Movie movie, Screen screen){
        this.id = id;
        this.showDate = showDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.movie = movie;

        for(Seat seat: screen.getSeats()){
            seatStatusMap.put(seat.getId(), SeatStatus.AVAILABLE);
            seatLocks.put(seat.getId(), new ReentrantLock());
        }
    }

    public LocalDate getDate(){
        return showDate;
    }

    public Movie getMovie(){
        return movie;
    }

    public LocalDate getShowDate(){
        return showDate;
    }

    public LocalTime getStartTime(){
        return startTime;
    }

    public LocalTime getEndTime(){
        return endTime;
    }
}
