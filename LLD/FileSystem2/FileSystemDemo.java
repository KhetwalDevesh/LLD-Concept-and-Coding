package FileSystem2;

public class FileSystemDemo {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder docs = new Folder("docs");
        Folder pics = new Folder("pics");
        FileSystemItem dummy = new Folder("shorts");
        docs.add(new File("resume.pdf", 140));
        docs.add(new File("notes.txt", 200));
        pics.add(new File("img1.png", 250));
        root.add(new File("info.txt", 100));
        root.add(docs);
        root.add(pics);
        root.display();
        System.out.println("Size: " + root.getSize() + "KB");
    }
}
