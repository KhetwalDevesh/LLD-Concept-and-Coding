package DesignPatterns.Structural.bridge;

public class Main {
    public static void main(String[] args){
        // mix any vehicle with any engine freely
        Vehicle petrolCar = new Car(new PetrolEngine());
        Vehicle electricCar = new Car(new ElectricEngine());
        Vehicle electricBike = new Bike(new ElectricEngine());

        petrolCar.drive();
        System.out.println();
        electricCar.drive();
        System.out.println();
        electricBike.drive();
    }
}
