package DesignPatterns.Behavioral.memento;

// Originator - creates and restores from Memento
public class TextEditor {
    private String content = "";

    public void write(String text){
        content += text;
        System.out.println("Content: " + content);
    }

    // saves current state
    public EditorMemento save(){
        System.out.println(" [Saved]");
        return new EditorMemento(content);
    }

    // restores from saved state
    public void restore(EditorMemento memento){
        content = memento.getContent();
        System.out.println(" [Restored] Content: " + content);
    }
}
