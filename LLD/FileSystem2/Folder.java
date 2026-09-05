package FileSystem2;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemItem {
    private int size;
    private final String name;
    List<FileSystemItem> children;

    Folder(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public int getSize() {
        int total = 0;
        for (FileSystemItem child : children) {
            total += child.getSize();
        }
        return total;
    }

    void add(FileSystemItem child) {
        children.add(child);
    }

    void remove(FileSystemItem child) {
        children.remove(child);
    }

    public void display() {
        display("");
    }

    public void display(String indent) {
        System.out.println(indent + "+ " + name + "/");
        for (FileSystemItem child : children) {
            child.display(indent + "    ");
        }
    }
}
