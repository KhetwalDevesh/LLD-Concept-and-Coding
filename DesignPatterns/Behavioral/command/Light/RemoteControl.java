package DesignPatterns.Behavioral.command.Light;

import java.util.Stack;

// Invoker - holds and executes commands
public class RemoteControl {
    private Stack<Command>history = new Stack<>();

    public void execute(Command command){
        command.execute();
        history.push(command);  // store for undo
    }

    public void undo(){
        if(!history.empty()){
            Command last = history.pop();
            System.out.println("Undo -> ");
            last.undo();
        } else {
            System.out.println("Nothing to undo");
        }
    }
}
