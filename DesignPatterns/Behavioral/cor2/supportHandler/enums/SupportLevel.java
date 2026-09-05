package DesignPatterns.Behavioral.cor2.supportHandler.enums;

public enum SupportLevel {
    L1(1),
    L2(2),
    L3(3);

    private final int value;

    SupportLevel(int val) {
        this.value = val;
    }

    public int getValue() {
        return this.value;
    }
}
