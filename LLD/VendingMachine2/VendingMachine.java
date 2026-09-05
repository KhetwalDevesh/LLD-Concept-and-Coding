package VendingMachine2;

import VendingMachine2.entities.Inventory;
import VendingMachine2.entities.Item;
import VendingMachine2.state.IdleState;
import VendingMachine2.state.VendingMachineState;

public class VendingMachine {
    private final static VendingMachine INSTANCE = new VendingMachine();
    private final Inventory inventory = new Inventory();
    private double balance;
    private VendingMachineState currentVendingMachineState;
    private Item selectedItem;

    public VendingMachine(){
        balance = 0;
        currentVendingMachineState = new IdleState(this);
    }

    public static VendingMachine getInstance(){
        return INSTANCE;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public double getBalance(){
        return balance;
    }

    public void addBalance(int value){
        balance += (double)value;
    }

    public void refundBalance(){
        System.out.println("Refunding: " + balance);
        balance = 0;
    }

    public void reset(){
        selectedItem = null;
        balance = 0;
    }

    public void setSelectedItem(Item item){
        selectedItem = item;
    }

    public Item getSelectedItem(){
        return selectedItem;
    }

    public void setState(VendingMachineState vendingMachineState){
        this.currentVendingMachineState = vendingMachineState;
    }

    public void dispenseItem(){
        Item item = selectedItem;
        if(balance >= item.getPrice()){
            inventory.reduceStock(selectedItem.getCode());
            balance -= item.getPrice();
            System.out.println("Dispensed: " + item.getName());
            if(balance > 0){
                System.out.println("Returning change: " + balance);
            }
        }
        reset();
        setState(new IdleState(this));
    }
}
