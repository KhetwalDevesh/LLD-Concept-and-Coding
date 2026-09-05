package ElevatorSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

import ElevatorSystem.enums.Direction;
import ElevatorSystem.models.Request;
import ElevatorSystem.observer.ElevatorObserver;
import ElevatorSystem.state.ElevatorState;
import ElevatorSystem.state.IdleState;

public class Elevator implements Runnable{
    private final int id;
    private AtomicInteger currentFloor;
    private ElevatorState state;
    private volatile boolean isRunning = true;
    private final TreeSet<Integer>upRequests;
    private final TreeSet<Integer>downRequests;

    // Observer Pattern: List of observers
    private final List<ElevatorObserver>observers = new ArrayList<>();

    public Elevator(int id){
        this.id = id;
        this.currentFloor = new AtomicInteger(1);
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>((a, b) -> b - a);
        this.state = new IdleState();
    }

    // --- Observer Pattern Methods ---
    public void addObserver(ElevatorObserver observer){
        observers.add(observer);
        observer.update(this);
    }

    public void notifyObservers(){
        for(ElevatorObserver observer: observers){
            observer.update(this);
        }
    }

    // --- State Pattern Methods ---
    public void setState(ElevatorState state){
        this.state = state;
        notifyObservers();
    }

    public void move(){
        state.move(this);
    }

    // --- Request Handling ---
    public synchronized void addRequest(Request request){
        System.out.println("Elevator: " + id + " processing: " + request);
        state.addRequest(this, request);
    }

    // --- Getters and Setters ---
    public int getId(){return id;}
    public int getCurrentFloor(){
        return currentFloor.get();
    }

    public void setCurrentFloor(int floor){
        this.currentFloor.set(floor);
        notifyObservers();
    }

    public Direction getDirection(){
        return state.getDirection();
    }

    public TreeSet<Integer> getUpRequests() {return upRequests;}
    public TreeSet<Integer> getDownRequests() {return downRequests;}
    public boolean isRunning() {return isRunning;}
    public void stopElevator() {this.isRunning = false;}

    @Override
    public void run(){
        while(isRunning){
            move();
            try {
                Thread.sleep(1000); // Simulate movement time
            } catch (InterruptedException e) {
                // TODO: handle exception
                Thread.currentThread().interrupt();
                isRunning = false;
            }
        }
    }
}
