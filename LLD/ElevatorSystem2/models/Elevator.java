package ElevatorSystem2.models;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

import ElevatorSystem2.enums.Direction;
import ElevatorSystem2.observers.ElevatorObserver;
import ElevatorSystem2.state.ElevatorState;
import ElevatorSystem2.state.IdleState;

public class Elevator implements Runnable{
    private final String id;
    private AtomicInteger currentFloor;
    private ElevatorState state;
    private volatile boolean isRunning;
    private final TreeSet<Integer>upRequests;
    private final TreeSet<Integer>downRequests;
    private final List<ElevatorObserver>observers = new ArrayList<>();

    public Elevator(String id){
        this.id = id;
        this.currentFloor = new AtomicInteger(1);
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>((a, b) -> b - a);
        this.state = new IdleState();
        this.isRunning = true;
    }

    public String getId(){
        return id;
    }

    public void move(){
        state.move(this);
    }

    public TreeSet<Integer>getUpRequests(){
        return upRequests;
    }

    public TreeSet<Integer>getDownRequests(){
        return downRequests;
    }

    public ElevatorState getState(){
        return state;
    }

    public void setState(ElevatorState state){
        this.state = state;
    }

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

    public void addObserver(ElevatorObserver observer){
        observers.add(observer);
    }

    public void notifyObservers(){
        for(ElevatorObserver observer: observers){
            observer.update(this);
        }
    }

    public void addRequest(Request request){
        System.out.println("Elevator: " + id + " processing: " + request);
        state.addRequest(this, request);
    }

    public void stopElevator(){
        this.isRunning = false;
    }

    @Override
    public void run(){
        while(isRunning){
            move();
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                // TODO: handle exception
                Thread.currentThread().interrupt();
                isRunning = false;
            }
        }
    }
}
