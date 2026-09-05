package DesignPatterns.Behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class Order implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String orderId;
    private String status;

    public Order(String orderId){
        this.orderId = orderId;
    }

    @Override
    public void addObserver(Observer observer){
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer){
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String event, Object data){
        for(Observer observer: observers){
            observer.update(event, data); // notify all
        }
    }

    // state change -> notify all observers
    public void setStatus(String status){
        this.status = status;
        System.out.println("\n[Order " + orderId + "] Status changed to: " + status);
        notifyObservers(status, orderId); // trigger notification
    }

    public String getStatus(){
        return status;
    }

    public String getOrderId(){
        return orderId;
    }
}
