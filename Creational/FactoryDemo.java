interface DigitalProduct {
    void deliver();
}

class Ebook implements DigitalProduct {
    public void deliver() {
        System.out.println("Delivering Ebook: Java Basics.pdf");
    }
}

class Video implements DigitalProduct {
    public void deliver() {
        System.out.println("Delivering Video: Design Patterns.mp4");
    }
}

class Music implements DigitalProduct {
    public void deliver() {
        System.out.println("Delivering Music: Classical.mp3");
    }
}

class ProductFactory {
    public DigitalProduct createProduct(String type) {
        switch (type.toLowerCase()) {
            case "ebook": return new Ebook();
            case "video": return new Video();
            case "music": return new Music();
            default: throw new IllegalArgumentException("Unknown product type: " + type);
        }
    }
}

public class FactoryDemo {
    public static void main(String[] args) {
        ProductFactory factory = new ProductFactory();

        DigitalProduct p1 = factory.createProduct("ebook");
        p1.deliver();

        DigitalProduct p2 = factory.createProduct("video");
        p2.deliver();
    }
}
