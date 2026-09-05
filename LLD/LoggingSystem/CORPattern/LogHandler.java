package LoggingSystem.CORPattern;

import LoggingSystem.enums.LogLevel;
import LoggingSystem.models.LogMessage;
import LoggingSystem.strategy.LogAppenderStrategy;

public abstract class LogHandler {
    public static int INFO = 1;
    public static int DEBUG = 2;
    public static int ERROR = 3;
    protected int level;
    protected LogHandler nextLogger;
    protected LogAppenderStrategy appenderStrategy;
    // Constructor to initialize with appender
    public LogHandler(int level, LogAppenderStrategy appenderStrategy){
        this.level = level;
        this.appenderStrategy = appenderStrategy;
    }

    // Set the next logger in the chain
    public void setNextLogger(LogHandler nextLogger){
        this.nextLogger = nextLogger;
    }

    public void logMessage(int level, String message){
        if(this.level >= level){
            LogLevel logLevel = intToLogLevel(level);
            LogMessage logMsg = new LogMessage(logLevel, message);
            if(appenderStrategy != null){
                appenderStrategy.append(logMsg);
            }
        } else if(nextLogger != null){
            nextLogger.logMessage(level, message);
        }
    }

    private LogLevel intToLogLevel(int level){
        switch (level) {
            case 1: return LogLevel.INFO;
            case 2: return LogLevel.DEBUG;
            case 3: return LogLevel.ERROR;
            default: return LogLevel.INFO;
        }
    }
}
