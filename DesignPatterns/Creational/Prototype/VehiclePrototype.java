package DesignPatterns.Creational.Prototype;

public class VehiclePrototype {
    interface Prototype {
        Prototype clone();
        }

    // Concrete Prototype
    static class Vehicle implements Prototype {
        private String brand;
        private String model;
        private String color;
        private String engineType;
        private int seats;
        private boolean sunroof;
        private boolean ac;

        // full constructor - expensive to build from scratch
        public Vehicle(String brand, String model, String color, String engineType, int seats, boolean sunroof, boolean ac){
            this.brand = brand;
            this.model = model;
            this.color = color;
            this.engineType = engineType;
            this.seats = seats;
            this.sunroof = sunroof;
            this.ac = ac;
            // Simulate expensive initialization
            System.out.println("Building Vehicle from scratch: " + brand + " " + model);
        }

        // copy constructor - used by clone()
        private Vehicle(Vehicle source){
            this.brand = source.brand;
            this.model = source.model;
            this.color = source.color;
            this.engineType = source.engineType;
            this.seats = source.seats;
            this.sunroof = source.sunroof;
            this.ac = source.ac;
        }

        @Override
        public Vehicle clone(){
            System.out.println("Cloning vehicle: " + brand + " " + model);
            return new Vehicle(this); // uses copy constructor
        }

        // setters for modifying cloned object
        public void setColor(String color){
            this.color = color;
        }

        public void setSunroof(boolean sunroof){
            this.sunroof = sunroof;
        }

        public void setSeats(int seats){
            this.seats = seats;
        }

        public void setEngineType(String engineType){
            this.engineType = engineType;
        }

        public void display(){
            System.out.println("-----------------------------------------");
            System.out.println("Brand          : " + brand);
            System.out.println("Model          : " + model);
            System.out.println("Color          : " + color);
            System.out.println("Engine         : " + engineType);
            System.out.println("Seats          : " + seats);
            System.out.println("Sunroof        : " + sunroof);
            System.out.println("AC             : " + ac);
            System.out.println("-----------------------------------------");
        }
    }

    public static void main(String[] args){
        // build base vehicle once (expensive)
        Vehicle baseCar = new Vehicle(
            "Toyota", "Innova",
            "White", "Diesel",
            7, false, true
        );
        System.out.println("\n--- Base Car ---");
        baseCar.display();

        // clone and modify - no expensive rebuild
        Vehicle redCar = baseCar.clone();
        redCar.setColor("Red");
        redCar.setSunroof(true);

        System.out.println("\nRed Car (cloned + modified) ---");
        redCar.display();

        Vehicle blackCar = baseCar.clone();
        blackCar.setColor("Black");
        blackCar.setSeats(6);

        System.out.println("\n--- Black Car (cloned + modified) ---");
        blackCar.display();

        System.out.println("\n--- Base Car unchanged ---");
        baseCar.display();
    }
}
