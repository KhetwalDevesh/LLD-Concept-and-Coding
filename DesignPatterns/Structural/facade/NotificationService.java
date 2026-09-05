package DesignPatterns.Structural.facade;

public class NotificationService {
    public void send(String message){
        System.out.println("[Notification] Sending: " + message);
    }
}
