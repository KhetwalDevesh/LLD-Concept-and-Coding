package DesignPatterns.Behavioral.template;

public class CarManufacturing extends VehicleManufacturing {
    @Override
    protected void buildFrame(){
        System.out.println("Building car frame with 4 doors");
    }
    @Override
    protected void installEngine(){
        System.out.println("Installing petrol engine");
    }
    @Override
    protected void addFeatures(){
        System.out.println("Adding AC, sunroof");
    }
}
