package VendingMachine2;

public class VendingMachine2Demo {
    // 1. select item
    // 2. insert coin
    // 3. dispense item

    // VendingMachine
    //   - instance
    //   - inventory
    //   - currentVendingMachineState
    //.  - balance
    //   - selectedItem
    //.  + addItem(Item item)
    //   + insertCoin(int coin)
    //   + selectItem(String code)
    //   + dispense()
    
    // State
    //   - VendingMachineState (I)
    //           - vendingMachine
    //           + insertCoin(int coin)
    //           + selectItem(String code)
    //           + dispense()
    //           + refund()
    //   - IdleState
    //.  - HasMoneyState
    //   - SelectedItemState
    //   - DispenseState
}
