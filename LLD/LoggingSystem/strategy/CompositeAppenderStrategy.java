package LoggingSystem.strategy;

import java.util.List;
import LoggingSystem.models.LogMessage;

public class CompositeAppenderStrategy implements LogAppenderStrategy {
    private final List<LogAppenderStrategy> appenders;

    public CompositeAppenderStrategy(List<LogAppenderStrategy> appenders) {
        this.appenders = appenders;
    }

    @Override
    public synchronized void append(LogMessage logMessage) {
        for (LogAppenderStrategy appender : appenders) {
            appender.append(logMessage);
        }
    }
}
