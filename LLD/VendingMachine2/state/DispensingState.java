package VendingMachine2.state;

import VendingMachine2.VendingMachine;

public class DispensingState extends VendingMachineState {
    DispensingState(VendingMachine machine){
        super(machine);
    }

    @Override
    public void selectItem(String code){
        System.out.println("Currently dispensing. Please wait");
    }

    @Override
    public void insertCoin(int coin){
        System.out.println("Currently dispensing. Please wait");
    }

    @Override
    public void dispense(){
        System.out.println("Already in dispense state.");
    }

    @Override
    public void refund(){
        System.out.println("Dispensing in progress. Refund not allowed.");
    }
}
