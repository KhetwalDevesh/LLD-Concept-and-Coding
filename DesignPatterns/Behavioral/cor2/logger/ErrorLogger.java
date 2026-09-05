package DesignPatterns.Behavioral.cor2.logger;

public class ErrorLogger extends Logger {
    public ErrorLogger(int level) {
        super(level);
    }

    public void write(String message) {
        System.out.println("Log LEVEL: ERROR | Message: " + message);
    }
}
