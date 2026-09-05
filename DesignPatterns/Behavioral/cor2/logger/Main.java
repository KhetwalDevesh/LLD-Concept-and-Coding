package DesignPatterns.Behavioral.cor2.logger;

public class Main {
    public static void main(String[] args) {
        Logger infoLogger = new InfoLogger(1);
        Logger debugLogger = new DebugLogger(2);
        Logger errorLogger = new ErrorLogger(3);
        infoLogger.setNext(debugLogger);
        debugLogger.setNext(errorLogger);
        infoLogger.logMessage(3, "error message");
    }
}
