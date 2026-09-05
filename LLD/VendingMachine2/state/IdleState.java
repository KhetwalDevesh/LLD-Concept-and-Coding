package VendingMachine2.state;

import VendingMachine2.VendingMachine;
import VendingMachine2.entities.Item;

public class IdleState extends VendingMachineState {
    public IdleState(VendingMachine machine){
        super(machine);
    }

    @Override
    public void selectItem(String code){
        Item item = vendingMachine.getInventory().getItem(code);
        if(!vendingMachine.getInventory().isItemAvailable(code)){
            System.out.println("Item not available");
            return;
        }
        vendingMachine.setSelectedItem(item);
        vendingMachine.setState(new ItemSelectedState(machine));
        System.out.println("Item selected: " + code);
    }

    @Override
    public void insertCoin(int coin){
        System.out.println("Please select an item before adding money");
    }

    @Override
    public void dispense(){
        System.out.println("No item selected");
    }

    @Override
    public void refund(){
        System.out.println("No money to refund");
    }
}
