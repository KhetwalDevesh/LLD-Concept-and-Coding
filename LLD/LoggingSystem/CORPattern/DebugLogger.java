package LoggingSystem.CORPattern;

import LoggingSystem.strategy.LogAppenderStrategy;

public class DebugLogger extends LogHandler {
    public DebugLogger(int level, LogAppenderStrategy appenderStrategy){
        super(level, appenderStrategy);
    }

}
