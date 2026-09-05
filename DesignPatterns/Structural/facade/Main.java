package DesignPatterns.Structural.facade;

public class Main {
    public static void main(String[] args){
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.placeOrder("iPhone 15", 99999.0);
        orderFacade.placeOrder("MacBook Pro", 199999.0);
        orderFacade.cancelOrder("iphone15");
    }
}
