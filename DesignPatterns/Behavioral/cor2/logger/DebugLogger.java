package DesignPatterns.Behavioral.cor2.logger;

public class DebugLogger extends Logger {
    public DebugLogger(int level) {
        super(level);
    }

    public void write(String message) {
        System.out.println("Log LEVEL: DEBUG | Message: " + message);
    }
}
