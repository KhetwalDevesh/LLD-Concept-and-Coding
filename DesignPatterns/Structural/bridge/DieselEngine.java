package DesignPatterns.Structural.bridge;

public class DieselEngine implements Engine{
    @Override
    public void start(){
        System.out.println("Diesel motor started - clatter");
    }
    @Override
    public String getType(){
        return "Diesel";
    }
}
