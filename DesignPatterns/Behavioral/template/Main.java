package DesignPatterns.Behavioral.template;

public class Main {
    public static void main(String[] args){
        System.out.println("=== Manufacturing Car ===");
        new CarManufacturing().manufacture();

        System.out.println("=== Manufacturing Bike ===");
        new BikeManufacturing().manufacture();

        System.out.println("=== Manufacturing Truck ===");
        new TruckManufacturing().manufacture();
    }
}
