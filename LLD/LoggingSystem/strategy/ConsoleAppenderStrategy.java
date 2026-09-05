package LoggingSystem.strategy;

import LoggingSystem.models.LogMessage;

public class ConsoleAppenderStrategy implements LogAppenderStrategy {
    @Override
    public void append(LogMessage logMessage){
        System.out.println(logMessage);
    }
}
