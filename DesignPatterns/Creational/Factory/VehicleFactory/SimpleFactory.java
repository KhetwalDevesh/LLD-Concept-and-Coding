package DesignPatterns.Creational.Factory.VehicleFactory;

public class SimpleFactory {
    // Product interface
    interface Vehicle{
        void start();
        void stop();
        String getType();
    }

    // Concrete products
    static class Bike implements Vehicle {
        private String model;
        public Bike(String model){
            this.model = model;
        }
        public void start(){
            System.out.println("Bike " + model + " start");
        }
        public void stop(){
            System.out.println("Bike " + model + " stop");
        }
        public String getType(){
            return "Bike";
        }
    }

    static class Car implements Vehicle {
        private String model;
        public Car(String model){
            this.model = model;
        }
        public void start(){
            System.out.println("Car " + model + " start");
        }
        public void stop(){
            System.out.println("Car " + model + " stop");
        }
        public String getType(){
            return "Car";
        }
    }

    static class Bus implements Vehicle {
        private String model;
        public Bus(String model){
            this.model = model;
        }
        public void start(){
            System.out.println("Bus " + model + " start");
        }
        public void stop(){
            System.out.println("Bus " + model + " stop");
        }
        public String getType(){
            return "Bus";
        }
    }

    // Simple Factory
    class VehicleFactory{
        public static Vehicle create(String type, String model){
            switch (type.toLowerCase()) {
                case "bike":
                    return new Bike(model);
                case "car":
                    return new Car(model);
                case "truck":
                    return new Bus(model);
                default:
                    throw new IllegalArgumentException("Unknown vehicle: " + type);
            }
        }
    }

    public static void main(String args[]){
        Vehicle bikeRoyalEnfield = VehicleFactory.create("bike", "Royal Enfield");
        bikeRoyalEnfield.start();
        bikeRoyalEnfield.stop();
    }
}
