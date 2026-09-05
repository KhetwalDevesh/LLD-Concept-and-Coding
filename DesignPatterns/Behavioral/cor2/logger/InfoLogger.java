package DesignPatterns.Behavioral.cor2.logger;

public class InfoLogger extends Logger {
    public InfoLogger(int level) {
        super(level);
    }

    public void write(String message) {
        System.out.println("Log LEVEL: INFO | Message: " + message);
    }
}
