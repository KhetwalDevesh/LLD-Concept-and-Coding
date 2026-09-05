package DesignPatterns.Structural.flyweight.forest;

// Context - stores EXTRINSIC (unique) state
public class Tree {
    private int x, y;   // unique per tree
    private TreeType type;   // shared flyweight

    public Tree(int x, int y, TreeType type){
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void draw(){
        type.draw(x, y);     // extrinsic state to flyweight
    }
}
