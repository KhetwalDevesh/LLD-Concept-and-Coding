package DesignPatterns.Structural.Composite;

public class Main {
    public static void main(String[] args){
        // files
        File f1 = new File("resume.pdf", 120);
        File f2 = new File("photo.png", 340);
        File f3 = new File("notes.txt", 20);
        File f4 = new File("project.zip", 500);
        File f5 = new File("report.docx", 200);

        // folders
        Folder documents = new Folder("Documents");
        Folder images = new Folder("Images");
        Folder root = new Folder("Root");

        // build tree
        documents.add(f1);
        documents.add(f3);
        documents.add(f5);

        images.add(f2);

        root.add(documents);
        root.add(images);
        root.add(f4);

        // display - client calls same method on all
        root.display("   ");

        System.out.println("\nTotal size: " + root.getSize() + " KB");
    }
}
