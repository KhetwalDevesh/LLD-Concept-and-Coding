package LoggingSystem;

import LoggingSystem.enums.LogLevel;
import LoggingSystem.strategy.ConsoleAppenderStrategy;
import LoggingSystem.strategy.FileAppenderStrategy;
import LoggingSystem.strategy.LogAppenderStrategy;
import LoggingSystem.LoggerControllers.Logger;
import LoggingSystem.LoggerControllers.LoggerBuilder;

public class LoggingSystemDemo {
    public static void main(String args[]){
        LogAppenderStrategy consoleAppender = new ConsoleAppenderStrategy();
        LogAppenderStrategy fileAppender    = new FileAppenderStrategy("logs.txt");

        Logger logger = new LoggerBuilder()
            .forLevel(LogLevel.INFO,  consoleAppender)
            .forLevel(LogLevel.DEBUG, consoleAppender)
            .forLevel(LogLevel.ERROR, consoleAppender, fileAppender)
            .build();

        System.out.println("--- INFO ---");
        logger.info("This is an information.");

        System.out.println("--- DEBUG ---");
        logger.debug("This is a debug level information.");

        System.out.println("--- ERROR ---");
        logger.error("This is an error information.");  // console + file
    }
}
