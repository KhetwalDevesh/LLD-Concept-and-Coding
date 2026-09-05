package DesignPatterns.Behavioral.observer.observers;

import DesignPatterns.Behavioral.observer.Observer;

public class SMSNotifier implements Observer {
    private String phone;

    public SMSNotifier(String phone){
        this.phone = phone;
    }

    @Override
    public void update(String event, Object data){
        System.out.println(" [SMS -> " + phone + "] Order " + data + " is now: " + event);
    }
}
