package LoggingSystem.CORPattern;
import LoggingSystem.strategy.LogAppenderStrategy;

public class InfoLogger extends LogHandler {
    public InfoLogger(int level, LogAppenderStrategy appenderStrategy){
        super(level, appenderStrategy);
    }

}