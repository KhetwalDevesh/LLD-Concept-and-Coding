package DesignPatterns.Structural.facade;

public class DeliveryService {
    public void schedule(String item){
        System.out.println("[Delivery] Scheduling delivery for: " + item);
    }
}
