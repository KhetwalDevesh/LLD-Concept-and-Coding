package DesignPatterns.Behavioral.template;

public class BikeManufacturing extends VehicleManufacturing {
    @Override
    protected void buildFrame(){
        System.out.println("Building bike frame with handles");
    }
    @Override
    protected void installEngine(){
        System.out.println("Installing 350cc engine");
    }
    @Override
    protected void addFeatures(){
        System.out.println("Adding headlight, speedometer");
    }
}
