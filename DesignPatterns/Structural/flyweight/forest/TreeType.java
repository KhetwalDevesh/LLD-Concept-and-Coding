package DesignPatterns.Structural.flyweight.forest;

// Flyweight - stores INTRINSIC (shared) state
public class TreeType {
    private String name;
    private String color;
    private String texture;

    public TreeType(String name, String color, String texture){
        this.name = name;
        this.color = color;
        this.texture = texture;
        System.out.println("[Created TreeType]: " + name);
    }

    // extrinsic state (x, y) passed in - not stored here
    public void draw(int x, int y){
        System.out.println("Drawing " + name + " [" + color + "/" + texture + "]" + " at (" + x + "," + y + ")");
    }
}
