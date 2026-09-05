package DesignPatterns.Structural.bridge;

public class ElectricEngine implements Engine {
    @Override
    public void start(){
        System.out.println("Electric motor started - silent");
    }
    @Override
    public String getType(){
        return "Electric";
    }
}
