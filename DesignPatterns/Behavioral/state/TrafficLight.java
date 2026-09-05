package DesignPatterns.Behavioral.state;

public class TrafficLight {
    private TrafficLightState currentState;
    public TrafficLight(){
        this.currentState = new RedState();
    }

    public void setState(TrafficLightState state){
        this.currentState = state;
    }

    public void change(){
        currentState.handle(this); // delegate to current state
    }
}
