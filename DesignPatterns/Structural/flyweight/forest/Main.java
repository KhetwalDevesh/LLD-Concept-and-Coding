package DesignPatterns.Structural.flyweight.forest;

public class Main {
    public static void main(String[] args){
        Forest forest = new Forest();
        System.out.println("=== Planting Trees ===");
        forest.plantTree(1, 2, "Oak", "Green", "Rough");
        forest.plantTree(3, 5, "Pine", "DarkGreen", "Smooth");
        forest.plantTree(7, 8, "Oak", "Green", "Rough");
        forest.plantTree(2, 9, "Pine", "DarkGreen", "Smooth");
        forest.plantTree(5, 1, "Oak", "Green", "Rough");
        forest.plantTree(10, 4, "Birch", "White", "Papery");
        forest.plantTree(6, 3, "Birch", "White", "Papery");

        forest.drawForest();

        System.out.println("\n=== Memory Stats ===");
        System.out.println("Total Trees planted : " + forest.getTreeCount());
        System.out.println("Unique TreeTypes : " + TreeTypeFactory.getTotalTypes());
        System.out.println("Memory saved : " + (forest.getTreeCount() - TreeTypeFactory.getTotalTypes() + " object(s) avoided"));
    }
}
