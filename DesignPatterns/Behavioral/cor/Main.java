package DesignPatterns.Behavioral.cor;

public class Main {
    public static void main(String[] args){
        L1Support l1 = new L1Support();
        L2Support l2 = new L2Support();
        L3Support l3 = new L3Support();

        l1.setNext(l2).setNext(l3); // L1 -> L2 -> L3

        // send requests
        l1.handle(1, "Password reset");
        System.out.println();
        l1.handle(2, "Payment failure");
        System.out.println();
        l1.handle(3, "Database Corruption");
    }
}
