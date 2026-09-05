package FileSystem;

// Leaf
public class File implements FileSystemItem {
    private final String name;
    private final int size;

    File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    public void display() {
        display("");
    }

    public void display(String indent) {
        System.out.printf(indent + name + " ( " + size + "KB )\n");
    }

    public int getSize() {
        return size;
    }
}
