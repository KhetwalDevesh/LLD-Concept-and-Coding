package DesignPatterns.Structural.bridge;

public class Car extends Vehicle {
    public Car(Engine engine){
        super(engine);
    }

    @Override
    public void drive(){
        System.out.println("Car [" + engine.getType() + "]:");
        engine.start();
        System.out.println("Driving on 4 wheels");
    }
}
