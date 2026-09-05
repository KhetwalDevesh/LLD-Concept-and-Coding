package LoggingSystem.CORPattern;

import LoggingSystem.strategy.LogAppenderStrategy;

public class ErrorLogger extends LogHandler{
    public ErrorLogger(int level, LogAppenderStrategy appenderStrategy){
        super(level, appenderStrategy);
    }
}
