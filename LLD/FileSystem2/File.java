package FileSystem2;

public class File implements FileSystemItem {
    private final String name;
    private final int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    public int getSize() {
        return this.size;
    }

    public void display() {
        display("");
    }

    public void display(String indent) {
        System.out.println(indent + name + "( " + size + "KB) ");
    }
}
