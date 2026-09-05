package DesignPatterns.Behavioral.memento;

public class Main {
    public static void main(String[] args){
        TextEditor editor = new TextEditor();
        EditorHistory history = new EditorHistory();

        // write and save
        editor.write("Hello");
        history.push(editor.save());

        editor.write("World");
        history.push(editor.save());

        editor.write("!!!");

        // undo
        System.out.println("\n--- Undo ---");
        editor.restore(history.pop());  // back to Hello World

        System.out.println("\n--- Undo ---");
        editor.restore(history.pop());  // back to Hello
    }
}
