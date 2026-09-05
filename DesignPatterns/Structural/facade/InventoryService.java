package DesignPatterns.Structural.facade;

public class InventoryService {
    public boolean check(String item){
        System.out.println("[Inventory] Checking stock for: " + item);
        return true;
    }
}
