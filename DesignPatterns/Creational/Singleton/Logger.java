package DesignPatterns.Creational.Singleton;

public class Logger {
    private static volatile Logger instance; // volatile keyword ensures visibility across threads
    private Logger(){} // Private constructor to prevent instantiation

    public static Logger getInstance(){
        if(instance == null){
            synchronized (Logger.class){ // Synchronize only when creating the instance
                if(instance == null){
                    instance = new Logger(); // Create the instance if it's still null
                }
            }
        }
        return instance;
    }

    public void log(String message){
        System.out.println("Log: " + message);
    }
}
