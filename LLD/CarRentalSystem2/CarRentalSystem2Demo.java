package CarRentalSystem2;

import java.time.LocalDate;

import CarRentalSystem2.enums.CarType;
import CarRentalSystem2.models.Car;
import CarRentalSystem2.models.Customer;
import CarRentalSystem2.models.Reservation;
import CarRentalSystem2.strategy.PaymentStrategy;
import CarRentalSystem2.strategy.UpiPaymentStrategy;

public class CarRentalSystem2Demo {
    public static void main(String[] args){
        // CarRentalSystem
        //    - cars
        //    - reservations
        //    - paymentStrategy
        //    + makeReservation(customer, car, startDate, endDate)
        //    + isCarAvailable(car, startDate, endDate)
        //.   + processPayment(amount)
        //    + cancelReservation(reservationId)
        //
        // Car
        //  - licenseNumber
        //. - model
        //. - type
        //  - rentalPricePerDay
        //  - isAvailable
        //
        // Customer
        //. - id
        //. - name
        //  - phone

        // Reservation
        //.  - id
        //   - customer
        //   - car
        //   - amount
        //.  - startDate
        //   - endDate
        CarRentalSystem carRentalSystem = new CarRentalSystem();
        PaymentStrategy upiPaymentStrategy = new UpiPaymentStrategy("1234@upi");
        carRentalSystem.setPaymentStrategy(upiPaymentStrategy);
        Car car1 = new Car("CAR1", CarType.SUV, "Hundai", 100, true);
        Car car2 = new Car("CAR2", CarType.SEDAN, "Verna", 200, true);
        Car car3 = new Car("CAR3", CarType.HATCHBACK, "Baleno", 300, true);

        Customer customer1 = new Customer("CUS-1", "Ashish", "12345");
        Customer customer2 = new Customer("CUS-2", "Amit", "12346");

        LocalDate startDate1 = LocalDate.of(2026, 7, 16);
        LocalDate endDate1 = LocalDate.of(2026, 7, 17);
        Reservation reservation1 = carRentalSystem.makeReservation(car1, customer1, startDate1, endDate1);
        if(reservation1!=null){
            boolean paymentStatus = carRentalSystem.getPaymentStrategy().processPayment(reservation1.getAmount());
            if(!paymentStatus){
                carRentalSystem.cancelReservation(reservation1.getId());
                System.out.println("Reservation unsuccessful for Customer : " + reservation1.getCustomer().getName() + " for Car " + reservation1.getCar().getLicenseNumber() + " from " + reservation1.getStartDate() + " to " + reservation1.getEndDate());
            } else {
                System.out.println("Reservation successful for Customer : " + reservation1.getCustomer().getName() + " for Car " + reservation1.getCar().getLicenseNumber() + " from " + reservation1.getStartDate() + " to " + reservation1.getEndDate());
            }
        } else{
             System.out.println("Reservation unsuccessful for Customer : " + customer1.getName() + " for Car " + car1.getLicenseNumber() + " from " + startDate1 + " to " + endDate1);
        }

        LocalDate startDate2 = LocalDate.of(2026, 7, 17);
        LocalDate endDate2 = LocalDate.of(2026, 7, 18);
        Reservation reservation2 = carRentalSystem.makeReservation(car1, customer2, startDate2, endDate2);
        if(reservation2!=null){
            boolean paymentStatus = carRentalSystem.getPaymentStrategy().processPayment(reservation2.getAmount());
            if(!paymentStatus){
                carRentalSystem.cancelReservation(reservation2.getId());
                System.out.println("Reservation unsuccessful for Customer : " + reservation2.getCustomer().getName() + " for Car " + reservation2.getCar().getLicenseNumber() + " from " + reservation2.getStartDate() + " to " + reservation2.getEndDate());
            } else {
                System.out.println("Reservation successful for Customer : " + reservation2.getCustomer().getName() + " for Car " + reservation2.getCar().getLicenseNumber() + " from " + reservation2.getStartDate() + " to " + reservation2.getEndDate());
            }
        } else {
            System.out.println("Reservation unsuccessful for Customer : " + customer2.getName() + " for Car " + car1.getLicenseNumber() + " from " + startDate2 + " to " + endDate2);
        }

    }
}
