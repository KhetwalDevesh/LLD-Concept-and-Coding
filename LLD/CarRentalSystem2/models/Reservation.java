package CarRentalSystem2.models;

import java.time.LocalDate;
import java.util.UUID;

public class Reservation {
    private final String id;
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;
    private double amount;

    public Reservation(Car car, Customer customer, LocalDate startDate, LocalDate endDate, double amount){
        this.id = "RES_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
        this.amount = amount;
    }

    public String getId(){
        return id;
    }

    public Car getCar(){
        return car;
    }

    public Customer getCustomer(){
        return customer;
    }

    public LocalDate getStartDate(){
        return startDate;
    }

    public LocalDate getEndDate(){
        return endDate;
    }

    public double getAmount(){
        return amount;
    }
}
