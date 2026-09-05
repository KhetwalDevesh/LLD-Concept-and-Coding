package DesignPatterns.Behavioral.cor2.supportHandler;

import DesignPatterns.Behavioral.cor2.supportHandler.enums.SupportLevel;

public class Main {
    public static void main(String[] args) {
        SupportHandler support1 = new L1Support(SupportLevel.L1);
        SupportHandler support2 = new L2Support(SupportLevel.L2);
        SupportHandler support3 = new L3Support(SupportLevel.L3);

        support1.setNext(support2);
        support2.setNext(support3);

        support1.handle(SupportLevel.L2, "payment issue");
    }
}
