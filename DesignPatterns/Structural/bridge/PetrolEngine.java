package DesignPatterns.Structural.bridge;

public class PetrolEngine implements Engine {
    @Override
    public void start(){
        System.out.println("Petrol Engine started - vroom!");
    }
    @Override
    public String getType(){
        return "Petrol";
    }
}
