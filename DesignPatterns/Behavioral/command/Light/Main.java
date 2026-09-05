package DesignPatterns.Behavioral.command.Light;

public class Main {
    public static void main(String[] args){
        // receivers
        Light livingLight = new Light("Living Room");
        Light bedLight = new Light("Bedroom");

        // invoker
        RemoteControl remote = new RemoteControl();
        // execute commands
        remote.execute(new LightOnCommand(bedLight));
        remote.execute(new LightOnCommand(livingLight));
        remote.execute(new LightOffCommand(bedLight));
        // undo last 2 commands
        System.out.println("\n--- Undo ---");
        remote.undo();
        remote.undo();
    }
}
