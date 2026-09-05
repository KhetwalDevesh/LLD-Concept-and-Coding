package BookMyShow2.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import BookMyShow.entities.Show;

public class Screen {
    private final Integer id;
    private Map<LocalDate, List<Show>>showsByDate;
    private List<Seat>seats;

    public Screen(int id, List<Seat>seats){
        this.id = id;
        this.seats = seats;
    }

    public void addShow(Show show){
        showsByDate.computeIfAbsent(show.getShowDate(), d -> new ArrayList<>()).add(show);
    }

    public List<Show> getShowsByDate(LocalDate date){
        return showsByDate.getOrDefault(date, List.of());
    }

    public List<Seat> getSeats(){
        return seats;
    }
}
