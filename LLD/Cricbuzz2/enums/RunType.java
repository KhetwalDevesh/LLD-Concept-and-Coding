package Cricbuzz2.enums;

public enum RunType {
    ZERO(0),
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    SIX(6);

    private final int value;

    RunType(int v) {
        this.value = v;
    }

    public int getValue() {
        return this.value;
    }

}
