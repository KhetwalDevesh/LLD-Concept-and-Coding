package DesignPatterns.Behavioral.cor2.supportHandler;

import DesignPatterns.Behavioral.cor2.supportHandler.enums.SupportLevel;

public abstract class SupportHandler {
    SupportLevel level;
    SupportHandler next;

    public SupportHandler(SupportLevel level) {
        this.level = level;
    }

    public void setNext(SupportHandler support) {
        this.next = support;
    }

    protected abstract void handle(SupportLevel level, String supportType);
}
