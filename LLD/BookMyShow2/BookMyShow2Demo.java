package BookMyShow2;

import java.util.ArrayList;
import java.util.List;

import BookMyShow2.entities.Movie;
import BookMyShow2.entities.Screen;
import BookMyShow2.entities.Seat;
import BookMyShow2.entities.Theatre;
import BookMyShow2.entities.User;
import BookMyShow2.enums.City;
import BookMyShow2.enums.SeatCategory;

public class BookMyShow2Demo {
    // Theatre
    //    - city
    //    - List<Screen>screens
    // Screen
    //    - Map<LocalDate, List<Show>>showsByDate
    //    - List<Seat>seats
    // Show
    //.   - date
    //    - startTime, endTime
    //    - movie
    //    - Map<Integer, SeatStatus>seatStatusMap;
    //    - Map<Integer, ReentrantLock>seatLocks;
    // Movie
    //    - name
    // User
    //    - name
    // Payment
    //    - status
    // Booking
    //.   - User user
    //    - Show show
    //    - List<Integer>seats
    User user1 = new User(1, "Amit");
    Movie movie = new Movie(1, "Avengers");
    Screen inoxScreen1 = new Screen(1, createSeats());
    Screen pvrScreen1 = new Screen(1, createSeats());
    Theatre inoxTheatreBangalore = new Theatre("TH_1", "INOX", City.BANGALORE, List.of(inoxScreen1));
    Theatre pvrTheatreBangalore = new Theatre("TH_2", "PVR", City.BANGALORE, List.of(pvrScreen1));

    public List<Seat> createSeats(){
        List<Seat>seats = new ArrayList<>();
        for(int i=1;i<=20;i++){
        Seat seat = new Seat(i, SeatCategory.SILVER);
        seats.add(seat);
        }
        return seats;
    }

}
