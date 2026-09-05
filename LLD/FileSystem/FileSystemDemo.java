package FileSystem;

public class FileSystemDemo {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder docs = new Folder("docs");
        Folder pics = new Folder("pics");

        docs.add(new File("resume.pdf", 120));
        docs.add(new File("notes.txt", 200));
        pics.add(new File("photo.png", 340));

        root.add(docs);
        root.add(pics);
        root.add(new File("todo.txt", 100));

        root.display();
        System.out.println("Total: " + root.getSize() + "KB");
    }
}
