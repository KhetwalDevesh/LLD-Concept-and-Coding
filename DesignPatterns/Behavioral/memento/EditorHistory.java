package DesignPatterns.Behavioral.memento;

import java.util.Stack;

public class EditorHistory {
    private Stack<EditorMemento>history = new Stack<>();
    public void push(EditorMemento memento){
        history.push(memento);
    }

    public EditorMemento pop(){
        if(!history.isEmpty()){
            return history.pop();
        }
        System.out.println("Nothing to undo");
        return null;
    }
}
