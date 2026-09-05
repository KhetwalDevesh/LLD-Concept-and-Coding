package DesignPatterns.Behavioral.observer;

import DesignPatterns.Behavioral.observer.observers.EmailNotifier;
import DesignPatterns.Behavioral.observer.observers.SMSNotifier;

public class Main {
    public static void main(String[] args){
        // create order Subject
        Order order = new Order("ORD-001");
        // attach observers
        Observer emailObserver = new EmailNotifier("abc@gmail.com");
        Observer smsObserver = new SMSNotifier("123456789");
        order.addObserver(emailObserver);
        order.addObserver(smsObserver);

        // state changes -> all observers notified automatically
        order.setStatus("PLACED");
        order.setStatus("CONFIRMED");
        order.setStatus("SHIPPED");
        order.setStatus("DELIVERED");

        // remove SMS Observer
        order.removeObserver(smsObserver);
        order.setStatus("CANCELLED");
    }
}
