package DesignPatterns.Behavioral.cor2.logger;

abstract class Logger {
    int level;
    public Logger next;

    public Logger(int level) {
        this.level = level;
    }

    void setNext(Logger logger) {
        this.next = logger;
    };

    public void logMessage(int level, String message) {
        if (level == this.level) {
            write(message);
        } else {
            next.logMessage(level, message);
        }
    }

    protected abstract void write(String message);
}
