package DesignPatterns.Structural.Composite;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent>children = new ArrayList<>();

    public Folder(String name){
        this.name = name;
    }

    public void add(FileSystemComponent component){
        children.add(component);
    }

    public void remove(FileSystemComponent component){
        children.remove(component);
    }

    @Override
    public void display(String indent){
        System.out.println(indent + "[Folder] " + name + " (" + getSize() + " KB)");
        for(FileSystemComponent child: children){
            child.display(indent + "    ");   // recurse into children
        }
    }

    @Override
    public int getSize(){
        int total = 0;
        for(FileSystemComponent child: children){
            total += child.getSize();       // sum of all children
        }
        return total;
    }
}
