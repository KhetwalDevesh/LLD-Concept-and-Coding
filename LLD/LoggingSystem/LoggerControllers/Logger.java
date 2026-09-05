package LoggingSystem.LoggerControllers;

import LoggingSystem.CORPattern.LogHandler;

public class Logger {
    private static volatile Logger instance;
    private volatile LogHandler chainHead;

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void setChain(LogHandler chainHead) {
        synchronized (Logger.class) {
            this.chainHead = chainHead;
        }
    }

    public void log(int level, String message) {
        if (chainHead == null) {
            System.out.println("Logger not configured. Call LoggerBuilder.build() first.");
            return;
        }
        chainHead.logMessage(level, message);
    }

    public void info(String message)  { log(LogHandler.INFO, message); }
    public void debug(String message) { log(LogHandler.DEBUG, message); }
    public void error(String message) { log(LogHandler.ERROR, message); }
}
