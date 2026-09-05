package DesignPatterns.Structural.bridge;

public class Bike extends Vehicle {
    public Bike(Engine engine){
        super(engine);
    }

    @Override
    public void drive(){
        System.out.println("Bike [" + engine.getType() + "]:");
        engine.start();
        System.out.println("Riding on 2 wheels");
    }
}
