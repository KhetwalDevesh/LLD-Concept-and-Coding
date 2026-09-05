package DesignPatterns.Creational.Builder;

public class Main {
    public static void main(String args[]){
        // Creating a car using the builder pattern
        Car.CarBuilder builder = new Car.CarBuilder();
        Car car1 = builder.setEngine("v8")
                   .setColor("Red")
                   .setSunroof(true)
                   .build();
        System.out.println(car1);

        // Creating another car with different specifications
        Car car2 = builder.setEngine("v6")
                   .setColor("Blue")
                   .setSeats(4)
                   .build();
        System.out.println(car2);
    }
}
