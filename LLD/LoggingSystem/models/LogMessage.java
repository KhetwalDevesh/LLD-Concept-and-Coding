package LoggingSystem.models;

import LoggingSystem.enums.LogLevel;

public class LogMessage {
    // Log level of the message (e.g., INFO, DEBUG, ERROR)
    private final LogLevel level;
    // the actual log message content
    private final String message;
    // Timestamp when the log message was created
    private final long timestamp;
    // Constructor to initialize log level and message, setting the timestamp to current time
    public LogMessage(LogLevel level, String message){
        this.level = level;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    // Returns the log level of the message
    public LogLevel getLevel(){
        return level;
    }

    public String getMessage(){
        return message;
    }

    public long getTimestamp(){
        return timestamp;
    }

    @Override
    public String toString(){
        return "[" + level + "] " + timestamp + " - " + message;
    }
}
