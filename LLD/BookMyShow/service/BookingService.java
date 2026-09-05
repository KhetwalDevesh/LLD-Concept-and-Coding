package BookMyShow.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import BookMyShow.entities.Booking;
import BookMyShow.entities.Payment;
import BookMyShow.entities.Show;
import BookMyShow.entities.User;
import BookMyShow.enums.PaymentStatus;

public class BookingService {
    private final Map<UUID, Booking>bookings = new HashMap<>();
    public Booking book(User user, Show show, List<Integer>seats){
        if(!show.lockSeats(seats)){
            throw new RuntimeException("Seats unavailable");
        }
        try {
            Payment payment = new Payment(PaymentStatus.SUCCESS);
            if(payment.getStatus() != PaymentStatus.SUCCESS){
                throw new RuntimeException("Payment failed");
            }
            show.confirmSeats(seats);
            Booking booking = new Booking(user, show, seats, payment);
            bookings.put(booking.getBookingId(), booking);
            return booking;
        } catch(RuntimeException e){
            show.releaseSeats(seats);
            throw e;
        }
    }

    public Booking getBooking(UUID bookingId){
        return bookings.get(bookingId);
    }

    public List<Booking> getBookingsForUser(User user){
        return bookings.values().stream().filter(b -> b.getUser().equals(user)).toList();
    }
}
