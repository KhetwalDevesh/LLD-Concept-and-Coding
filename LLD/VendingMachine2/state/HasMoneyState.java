package VendingMachine2.state;

import VendingMachine2.VendingMachine;
import VendingMachine2.entities.Item;

public class HasMoneyState extends VendingMachineState{
    HasMoneyState(VendingMachine machine){
        super(machine);
    }

    @Override
    public void selectItem(String code){
        System.out.println("Item already selected.");
    }

    @Override
    public void insertCoin(int coin){
        System.out.println("Already received sufficient amount.");
    }

    @Override
    public void dispense(){
        vendingMachine.setState(new DispensingState(vendingMachine));
        vendingMachine.dispenseItem();
    }

    @Override
    public void refund(){
        vendingMachine.refundBalance();
        vendingMachine.reset();
        vendingMachine.setState(new IdleState(vendingMachine));
    }
}
