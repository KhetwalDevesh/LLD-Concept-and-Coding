package LoggingSystem.strategy;

import java.io.FileWriter;
import java.io.IOException;

import LoggingSystem.models.LogMessage;

public class FileAppenderStrategy implements LogAppenderStrategy {
    private final String filePath; // Path to the log file

    // Constructor to set the file path
    public FileAppenderStrategy(String filePath){
        this.filePath = filePath;
    }

    @Override
    public synchronized void append(LogMessage logMessage){
        try(FileWriter writer = new FileWriter(filePath, true)){
            writer.write(logMessage.toString() + "n"); // Write log to file
        } catch (IOException e){
            e.printStackTrace(); // Print error if file writing fails
        }
    }
}
