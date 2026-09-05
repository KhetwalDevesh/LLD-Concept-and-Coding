package DesignPatterns.Behavioral.cor;

abstract class SupportHandler {
    protected SupportHandler next;

    public SupportHandler setNext(SupportHandler nextSupportHandler) {
        this.next = nextSupportHandler;
        return next; // allows chaining
    }

    public abstract void handle(int level, String issue);
}
