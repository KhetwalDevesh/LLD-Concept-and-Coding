package DesignPatterns.Behavioral.template;

public class TruckManufacturing extends VehicleManufacturing {
    @Override
    protected void buildFrame(){
        System.out.println("Building heavy duty truck frame");
    }
    @Override
    protected void installEngine(){
        System.out.println("Installing diesel engine");
    }
    @Override
    protected void addFeatures(){
        System.out.println("Adding cargo bed, air brakes");
    }
}
