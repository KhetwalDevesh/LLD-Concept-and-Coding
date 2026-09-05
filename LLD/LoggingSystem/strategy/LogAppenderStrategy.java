package LoggingSystem.strategy;

import LoggingSystem.models.LogMessage;

public interface LogAppenderStrategy {
    void append(LogMessage logMessage);
}
