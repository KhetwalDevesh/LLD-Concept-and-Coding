package DesignPatterns.Behavioral.observer2;

import java.util.ArrayList;
import java.util.List;

public class ObserverDemo {
    public static void main(String[] args) {
        Subject subject = new Subject();
        IObserver observerA = new ObserverA();
        IObserver observerB = new ObserverB();
        IObserver observerC = new ObserverC();
        subject.addObserver(observerA);
        subject.addObserver(observerB);
        subject.addObserver(observerC);
        subject.notifyObservers();
        subject.removeObserver(observerB);
        subject.notifyObservers();
    }
}

class Subject {
    List<IObserver> observers = new ArrayList<>();

    void notifyObservers() {
        for (IObserver observer : observers) {
            observer.update();
        }
    };

    void addObserver(IObserver observer) {
        observers.add(observer);
    }

    void removeObserver(IObserver observer) {
        observers.remove(observer);
    }
}

interface IObserver {
    void update();
}

class ObserverA implements IObserver {
    public void update() {
        System.out.println("Update from Observer A");
    }
}

class ObserverB implements IObserver {
    public void update() {
        System.out.println("Update from Observer B");
    }
}

class ObserverC implements IObserver {
    public void update() {
        System.out.println("Update from Observer C");
    }
}
