package DesignPatterns.Behavioral.command.Light;

// Receiver - device being controlled
public class Light {
    private String location;

    public Light(String location){
        this.location = location;
    }

    public void turnOn(){
        System.out.println(location + " Light ON");
    }

    public void turnOff(){
        System.out.println(location + " Light OFF");
    }
}
