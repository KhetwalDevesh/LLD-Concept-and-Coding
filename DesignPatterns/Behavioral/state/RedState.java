package DesignPatterns.Behavioral.state;

public class RedState implements TrafficLightState {
    @Override
    public void handle(TrafficLight light){
        System.out.println("RED - Stop!");
        light.setState(new GreenState()); // Red -> Yellow
    }
}
