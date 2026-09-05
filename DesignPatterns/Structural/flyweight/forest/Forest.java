package DesignPatterns.Structural.flyweight.forest;

import java.util.ArrayList;
import java.util.List;

public class Forest {
    private List<Tree>trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, String color, String texture){
        TreeType type = TreeTypeFactory.getTreeType(name, color, texture);
        trees.add(new Tree(x, y, type));
    }

    public void drawForest(){
        System.out.println("\n=== Drawing Forest ===");
        for(Tree tree: trees){
            tree.draw();
        }
    }

    public int getTreeCount(){
        return trees.size();
    }
}
