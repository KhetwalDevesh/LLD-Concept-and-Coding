package FileSystem;

import java.util.ArrayList;
import java.util.List;

// Composite
public class Folder implements FileSystemItem {
    private final String name;
    private final List<FileSystemItem> children = new ArrayList<>();

    Folder(String name) {
        this.name = name;
    }

    void add(FileSystemItem item) {
        children.add(item);
    }

    void remove(FileSystemItem item) {
        children.remove(item);
    }

    public void display() {
        display("");
    }

    public void display(String indent) {
        System.out.printf(indent + "+ " + name + "/\n");
        for (FileSystemItem child : children) {
            child.display(indent + "    ");
        }
    }

    public int getSize() {
        int total = 0;
        for (FileSystemItem child : children) {
            total += child.getSize();
        }
        return total;
    }
}
