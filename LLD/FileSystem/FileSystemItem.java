package FileSystem;

interface FileSystemItem {
    void display();

    void display(String indent);

    int getSize(); // KB
}
