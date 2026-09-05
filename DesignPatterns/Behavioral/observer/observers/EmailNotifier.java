package DesignPatterns.Behavioral.observer.observers;

import DesignPatterns.Behavioral.observer.Observer;

public class EmailNotifier implements Observer {
    private String email;

    public EmailNotifier(String email){
        this.email = email;
    }

    @Override
    public void update(String event, Object data){
        System.out.println(" [Email -> " + email + "] Order " + data + " is now: " + event);
    }
}
