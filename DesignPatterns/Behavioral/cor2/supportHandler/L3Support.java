package DesignPatterns.Behavioral.cor2.supportHandler;

import DesignPatterns.Behavioral.cor2.supportHandler.enums.SupportLevel;

public class L3Support extends SupportHandler {
    public L3Support(SupportLevel level) {
        super(level);
    }

    protected void handle(SupportLevel level, String task) {
        if (level == this.level) {
            System.out.println("L3 support resolved: " + task);
        } else if (level.getValue() > this.level.getValue()) {
            this.next.handle(level, task);
        } else {
            System.out.println("Current support level: " + this.level + " Cannot be resolved here.");
        }
    }
}
