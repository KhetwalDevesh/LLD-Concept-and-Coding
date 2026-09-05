package DesignPatterns.Structural.Proxy2;

interface Image {
    void display();
}

class HighResImage implements Image {
    private final String file;

    HighResImage(String file) {
        this.file = file;
    }

    public void display() {
        System.out.println("Image: " + file);
    }
}

class ImageProxy implements Image {
    private final String file;
    private HighResImage real;

    ImageProxy(String file) {
        this.file = file;
    }

    public void display() {
        if (real == null) {
            System.out.println("\nFetching real image");
            real = new HighResImage(file);
        } else {
            System.out.println("\nFetching cached image");
        }
        real.display();
    }
}

public class ImageProxyDemo {
    public static void main(String[] args) {
        Image img1 = new ImageProxy("img1.jpg");
        Image img2 = new ImageProxy("img2.png");
        img1.display();
        img1.display();
        img2.display();
        img2.display();
        img2.display();
    }
}
