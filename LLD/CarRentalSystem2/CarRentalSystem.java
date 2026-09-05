package CarRentalSystem2;

import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import CarRentalSystem2.models.Car;
import CarRentalSystem2.models.Customer;
import CarRentalSystem2.models.Reservation;
import CarRentalSystem2.strategy.PaymentStrategy;

public class CarRentalSystem {
    private final String id;
    private Map<String, Car>cars;
    private Map<String, Reservation>reservations;
    private PaymentStrategy paymentStrategy;

    public CarRentalSystem(){
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.cars = new ConcurrentHashMap<>();
        this.reservations = new ConcurrentHashMap<>();
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public PaymentStrategy getPaymentStrategy(){
        return paymentStrategy;
    }

    public Reservation makeReservation(Car car, Customer customer, LocalDate startDate, LocalDate endDate){
        if(isCarAvailable(car, startDate, endDate)){
            long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1;
            double amount = car.getRentalPricePerDay() * days;
            Reservation reservation = new Reservation(car, customer, startDate, endDate, amount);
            reservations.put(reservation.getId(), reservation);
            car.setAvailable(false);
            return reservation;
        }
        return null;
    }

    public void cancelReservation(String reservationId){
        Reservation reservation = reservations.remove(reservationId);
        if(reservation != null){
            reservation.getCar().setAvailable(true);
        }
    }

    public boolean isCarAvailable(Car car, LocalDate startDate, LocalDate endDate){
        for(Reservation reservation: reservations.values()){
            if(reservation.getCar().equals(car)){
                // overlap: new range starts before existing ends AND new range ends after existing starts
                if(!startDate.isAfter(reservation.getEndDate()) && !endDate.isBefore(reservation.getStartDate())){
                    return false;
                }
            }
        }
        return true;
    }

    public void addCar(Car car){
        cars.put(car.getLicenseNumber(), car);
    }
}
