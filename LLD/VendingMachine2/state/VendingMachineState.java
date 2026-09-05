package VendingMachine2.state;

import VendingMachine2.VendingMachine;

public abstract class VendingMachineState {
    VendingMachine vendingMachine;
    VendingMachineState(VendingMachine machine){
        this.vendingMachine = machine;
    }

    public abstract void selectItem(String code);
    public abstract void insertCoin(int coin);
    public abstract void dispense();
    public abstract void refund();
}
