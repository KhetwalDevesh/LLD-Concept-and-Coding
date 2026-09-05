package DesignPatterns.Creational.Factory.VehicleFactory;

// Petrol vs Electric Vehicle Family
public class AbstractFactory {
    // Abstract products
    interface Engine {
        void start();
        void stop();
        String getEngineType();
        int getPower(); // in bhp
    }

    interface Battery {
        void charge();
        int getCapacity(); // in kWh or litres
        String getBatteryType();
    }

    interface Transmission {
        void shiftGear(int gear);
        String getTransmissionType();
    }

    // Petrol family products
    static class PetrolEngine implements Engine {
        public void start(){
            System.out.println("Petrol engine started - vroom!!!");
        }
        public void stop(){
            System.out.println("Petrol engine stopped");
        }
        public String getEngineType(){
            return "Internal Combustion Engine";
        }
        public int getPower(){
            return 120;
        }
    }

    static class PetrolTank implements Battery {
        public void charge(){
            System.out.println("Filling petrol tank at fuel station");
        }
        public int getCapacity(){
            return 45;
        }
        public String getBatteryType(){
            return "Petrol Tank - 45 litres";
        }
    }

    static class ManualTransmission implements Transmission {
        public void shiftGear(int gear){
            System.out.println("Manual gear shifted to: " + gear);
        }
        public String getTransmissionType(){
            return "6-speed Manual";
        }
    }

    // Electricity family products
    static class ElectricMotor implements Engine {
        public void start(){
            System.out.println("Electric motor started - silent.");
        }
        public void stop(){
            System.out.println("Electric motor stopped.");
        }
        public String getEngineType(){
            return "Permanent Magnet AC Motor";
        }
        public int getPower(){
            return 150;
        }
    }

    static class LithiumBattery implements Battery {
        public void charge(){
            System.out.println("Charging lithium battery at EV station");
        }
        public int getCapacity(){
            return 75;
        }
        public String getBatteryType(){
            return "Lithium Ion - 75kWh";
        }
    }

    static class AutomaticTransmission implements Transmission {
        public void shiftGear(int gear){
            System.out.println("Auto transmission - single speed");
        }
        public String getTransmissionType(){
            return "Single speed automatic";
        }
    }

    // Diesel family products
    static class DieselEngine implements Engine {
        public void start(){
            System.out.println("Diesel engine started - clatter");
        }
        public void stop(){
            System.out.println("Diesel engine stopped");
        }
        public String getEngineType(){
            return "Common Rail Diesel Engine";
        }
        public int getPower(){
            return 200;
        }
    }

    static class DieselTank implements Battery {
        public void charge(){
            System.out.println("Filling diesel tank at ");
        }
        public int getCapacity(){
            return 60;
        }
        public String getBatteryType(){
            return "Diesel Tank - 60 litres";
        }
    }

    static class AutomaticDieselTransmission implements Transmission {
        public void shiftGear(int gear){
            System.out.println("Torque converter shifted to - " + gear);
        }
        public String getTransmissionType(){
            return "8-speed Automatic";
        }
    }

    // Abstract Factory - creates a FAMILY of vehicle components
    interface VehicleComponentFactory {
        Engine createEngine();
        Battery createBattery();
        Transmission createTransmission();
    }

    // Concrete Factories - one per fuel type
    static class PetrolVehicleFactory implements VehicleComponentFactory {
        public Engine createEngine(){
            return new PetrolEngine();
        }
        public Battery createBattery(){
            return new PetrolTank();
        }
        public Transmission createTransmission(){
            return new ManualTransmission();
        }
    }

    static class ElectricVehicleFactory implements VehicleComponentFactory {
        public Engine createEngine(){
            return new ElectricMotor();
        }
        public Battery createBattery(){
            return new LithiumBattery();
        }
        public Transmission createTransmission(){
            return new AutomaticTransmission();
        }
    }

    static class DieselVehicleFactory implements VehicleComponentFactory {
        public Engine createEngine(){
            return new DieselEngine();
        }
        public Battery createBattery(){
            return new DieselTank();
        }
        public Transmission createTransmission(){
            return new AutomaticDieselTransmission();
        }
    }

    static class VehicleAssembler {
        private Engine engine;
        private Battery battery;
        private Transmission transmission;

        public VehicleAssembler(VehicleComponentFactory factory){
            this.engine = factory.createEngine();
            this.battery = factory.createBattery();
            this.transmission = factory.createTransmission();
        }

        public void assemble(){
            System.out.println("======= Assembling Vehicle =======");
            System.out.println("Engine       : " + engine.getEngineType());
            System.out.println("Power        : " + engine.getPower() + " bhp");
            System.out.println("Battery/Tank : " + battery.getBatteryType());
            System.out.println("Capacity     : " + battery.getCapacity());
            System.out.println("Transmission : " + transmission.getTransmissionType());
            System.out.println("==================================\n");
        }

        public void driveTest() {
            System.out.println("--- Drive Test ---");
            engine.start();
            battery.charge();
            transmission.shiftGear(1);
            transmission.shiftGear(2);
            transmission.shiftGear(3);
            engine.stop();
            System.out.println("------------------\n");
        }
    }

    public static void main(String args[]){
        VehicleAssembler petrolCar = new VehicleAssembler(new PetrolVehicleFactory());
        VehicleAssembler electricCar = new VehicleAssembler(new ElectricVehicleFactory());
        VehicleAssembler dieselCar = new VehicleAssembler(new DieselVehicleFactory());

        petrolCar.assemble();
        petrolCar.driveTest();

        electricCar.assemble();
        electricCar.driveTest();

        dieselCar.assemble();
        dieselCar.driveTest();
    }

}
