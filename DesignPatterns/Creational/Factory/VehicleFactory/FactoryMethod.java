package DesignPatterns.Creational.Factory.VehicleFactory;

// Vehicle Service Center
public class FactoryMethod {
    // Product interface
    interface Vehicle{
        void start();
        void service();
        String getBrand();
        String getFuelType();
    }

    // Concrete products
    static class HondaCity implements Vehicle {
        public void start(){
            System.out.println("Honda City started");
        }
        public void service(){
            System.out.println("Honda City - oil change, filter");
        }
        public String getBrand(){
            return "Honda";
        }
        public String getFuelType(){
            return "Petrol";
        }
    }

    // Abstract Creator
    static abstract class ServiceCenter{
        //factory method - subclass decides which vehicle to service
        protected abstract Vehicle createVehicle();

        // business logic - same for all service centers
        public void performService(){
            Vehicle vehicle = createVehicle();
            System.out.println("========== Service Center ==========");
            System.out.println("Brand : " + vehicle.getBrand());
            System.out.println("Fuel : " + vehicle.getFuelType());
            System.out.println("Step 1 : Vehicle inspection");
            vehicle.start();
            System.out.println("Step 2 : Performing Service");
            vehicle.service();
            System.out.println("Step 3 : Quality check");
            System.out.println("Step 4 : Ready for delivery");
            System.out.println("=======================================\n");
        }
    }

    // Concrete Creators - each knows its own vehicle
    static class HondaServiceCenter extends ServiceCenter {
        @Override
        protected Vehicle createVehicle(){
            return new HondaCity();
        }
    }

    public static void main(String args[]){
        ServiceCenter honda = new HondaServiceCenter();
        honda.performService();
    }
}
