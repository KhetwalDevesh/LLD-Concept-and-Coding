package DesignPatterns.Structural.bridge;

abstract class Vehicle {
    protected Engine engine; // bridge to implementation

    public Vehicle(Engine engine){
        this.engine = engine;
    }

    public abstract void drive();
}
