package LoggingSystem.LoggerControllers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import LoggingSystem.CORPattern.DebugLogger;
import LoggingSystem.CORPattern.ErrorLogger;
import LoggingSystem.CORPattern.InfoLogger;
import LoggingSystem.CORPattern.LogHandler;
import LoggingSystem.enums.LogLevel;
import LoggingSystem.strategy.CompositeAppenderStrategy;
import LoggingSystem.strategy.LogAppenderStrategy;

public class LoggerBuilder {
    private final Map<LogLevel, LogAppenderStrategy> levelAppenders = new HashMap<>();

    public LoggerBuilder forLevel(LogLevel level, LogAppenderStrategy... appenders) {
        LogAppenderStrategy strategy = appenders.length == 1
                ? appenders[0]
                : new CompositeAppenderStrategy(List.of(appenders));
        levelAppenders.put(level, strategy);
        return this;
    }

    public Logger build() {
        LogHandler error = new ErrorLogger(LogHandler.ERROR, levelAppenders.get(LogLevel.ERROR));
        LogHandler debug = new DebugLogger(LogHandler.DEBUG, levelAppenders.get(LogLevel.DEBUG));
        LogHandler info  = new InfoLogger(LogHandler.INFO,  levelAppenders.get(LogLevel.INFO));
        info.setNextLogger(debug);
        debug.setNextLogger(error);
        Logger logger = Logger.getInstance();
        logger.setChain(info);
        return logger;
    }
}
