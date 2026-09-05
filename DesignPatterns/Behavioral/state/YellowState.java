package DesignPatterns.Behavioral.state;

public class YellowState implements TrafficLightState{
    @Override
    public void handle(TrafficLight light){
        System.out.println("YELLOW - Slow down!");
        light.setState(new RedState()); // Yellow -> Green
    }
}
