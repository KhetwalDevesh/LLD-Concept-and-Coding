package DesignPatterns.Behavioral.state;

public class GreenState implements TrafficLightState {
    @Override
    public void handle(TrafficLight light) {
        System.out.println("GREEN - Go!");
        light.setState(new YellowState()); // Green -> Yellow
    }
}
