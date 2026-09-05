package BookMyShow.controllers;

import java.util.List;
import java.util.UUID;

import BookMyShow.entities.Booking;
import BookMyShow.entities.Show;
import BookMyShow.entities.User;

public class BookingController {
    private final BookingService bookingService;

    public BookingController(){
        this.bookingService = new BookingService();
    }

    public Booking createBooking(User user, Show show, List<Integer>seats){
        Booking booking = bookingService.book(user, show, seats);
        return booking;
    }

    public Booking getBooking(UUID bookingId){
        return bookingService.getBooking(bookingId);
    }

    public List<Booking> getBookingsForUser(User user){
        return bookingService.getBookingsForUser(user);
    }
}
