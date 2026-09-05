package DesignPatterns.Structural.flyweight.forest;

import java.util.HashMap;
import java.util.Map;

// Flyweight Factory - returns existing or creates new
public class TreeTypeFactory {
    private static Map<String, TreeType> cache = new HashMap<>();

    public static TreeType getTreeType(String name, String color, String texture){
        String key = name + "_" + color + "_" + texture;
        if(!cache.containsKey(key)){
            cache.put(key, new TreeType(name, color, texture));
        } else {
            System.out.println("[Reusing TreeType]: " + name);
        }
        return cache.get(key);
    }

    public static int getTotalTypes(){
        return cache.size();
    }
}
