package BookMyShow;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import BookMyShow.controllers.BookingController;
import BookMyShow.controllers.TheatreController;
import BookMyShow.entities.Booking;
import BookMyShow.entities.Movie;
import BookMyShow.entities.Screen;
import BookMyShow.entities.Seat;
import BookMyShow.entities.Show;
import BookMyShow.entities.Theatre;
import BookMyShow.entities.User;
import BookMyShow.enums.City;
import BookMyShow.enums.SeatCategory;

public class BookMyShowApp {
    private TheatreController theatreController;
    private BookingController bookingController;

    public static void main(String[] args){
        BookMyShowApp app = new BookMyShowApp();
        app.initialize();
        app.userFlow();
    }

    private void initialize(){
        theatreController = new TheatreController();
        bookingController = new BookingController();

        // 1. Create Movies
        Movie baahubali = new Movie("BAAHUBALI");
        Movie avengers = new Movie("AVENGERS");

        // 2. Create Theatre -> Screens -> Seats
        Screen inoxScreen1 = new Screen(1, createSeats());
        Theatre inoxTheatreBangalore = new Theatre(
            "INOX",
            City.BANGALORE,
            List.of(inoxScreen1)
        );

        Screen pvrScreen1 = new Screen(1, createSeats());
        Theatre pvrTheatreDelhi = new Theatre(
            "PVR",
            City.DELHI,
            List.of(pvrScreen1)
        );

        theatreController.addTheatre(inoxTheatreBangalore);
        theatreController.addTheatre(pvrTheatreDelhi);

        // 3. Create Shows
        Show inoxMorningShowToday = new Show(baahubali, inoxScreen1, LocalDate.now(), LocalTime.of(8, 0));
        Show inoxAfternoonShowToday = new Show(baahubali, inoxScreen1, LocalDate.now(), LocalTime.of(15, 0));
        Show inoxEveningShowToday = new Show(avengers, inoxScreen1, LocalDate.now(), LocalTime.of(18, 0));
        Show pvrMorningShowTomorrow = new Show(baahubali, pvrScreen1, LocalDate.now().plusDays(1), LocalTime.of(9, 0));

        // Attach shows to screens
        inoxScreen1.addShow(inoxMorningShowToday);
        inoxScreen1.addShow(inoxAfternoonShowToday);
        inoxScreen1.addShow(inoxEveningShowToday);
        pvrScreen1.addShow(pvrMorningShowTomorrow);
    }

    // USER FLOW (END TO END)
    private void userFlow(){
        // User enters system
        User user = new User("U1", "Shrayansh");
        System.out.println("User logged in: Shrayansh");

        // 1. User selects city
        City selectedCity = City.BANGALORE;
        System.out.println("Selected city: " + selectedCity);

        // 2. for specific date, Show movies running in City
        LocalDate selectedDate = LocalDate.now();
        System.out.println("Selected Date: " + selectedDate);
        Set<Movie>movies = theatreController.getMovies(selectedCity, selectedDate);
        System.out.println("Movies available");
        movies.forEach(m -> System.out.println(" - " + m.getName()));

        // 3. User selects movie
        Movie selectedMovie = movies.iterator().next(); // selecting first movie
        System.out.println("Selected movie: " + selectedMovie.getName());

        // 4. Show theatres and show times in city
        List<Theatre> theatres = theatreController.getTheatres(selectedCity, selectedMovie, selectedDate);
        System.out.println("Theatres available");
        theatres.forEach(t -> System.out.println(" - " + t.getName()));

        // User selects theatre
        Theatre selectedTheatre = theatres.get(0);
        System.out.println("Selected theatre: " + selectedTheatre.getName());

        // Show running shows for movie + data + theatre
        List<Show>shows = theatreController.getShows(selectedMovie, selectedDate, selectedTheatre);
        System.out.println("Shows available");
        shows.forEach(s -> System.out.println(" - " + s.getStartTime()));

        // User selects show
        Show selectedShow = shows.get(0);
        System.out.println("Selected Show Time: " + selectedShow.getStartTime());

        // User selects seats
        List<Integer> selectedSeats = List.of(1, 2, 3);
        System.out.println("Selected seats: " + selectedSeats);

        // Booking + Payment
        Booking booking = bookingController.createBooking(user, selectedShow, selectedSeats);
        System.out.println("BOOKING SUCCESSFUL");
        System.out.println("Booking ID: " + booking.getBookingId());
    }

    private List<Seat> createSeats(){
        List<Seat>seats = new ArrayList<>();
        for(int i=1;i<=20;i++){
            seats.add(new Seat(i, SeatCategory.SILVER));
        }
        return seats;
    }

}
