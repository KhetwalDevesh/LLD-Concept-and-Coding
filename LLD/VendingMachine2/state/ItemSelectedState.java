package VendingMachine2.state;

import VendingMachine2.VendingMachine;
import VendingMachine2.entities.Item;

public class ItemSelectedState extends VendingMachineState {
    public ItemSelectedState(VendingMachine machine){
        super(machine);
    }

    @Override
    public void selectItem(String code){
        System.out.println("Item already selected.");
    }

    @Override
    public void insertCoin(int coin){
        vendingMachine.addBalance(coin);
        if(vendingMachine.getBalance()>=vendingMachine.getSelectedItem().getPrice()){
            vendingMachine.setState(new HasMoneyState(vendingMachine));
            System.out.println("Sufficient money received");
        }
    }

    @Override
    public void dispense(){
        System.out.println("Please add sufficient money");
    }

    @Override
    public void refund(){
        vendingMachine.refundBalance();
        vendingMachine.reset();
        vendingMachine.setState(new IdleState(vendingMachine));
    }
}
