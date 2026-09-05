package DesignPatterns.Behavioral.memento;


// Memento - stores snapshot of state
public class EditorMemento {
    private final String content;    // immutable snapshot

    public EditorMemento(String content){
        this.content = content;
    }

    public String getContent(){
        return content;
    }
}
