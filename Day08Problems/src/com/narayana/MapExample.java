package com.narayana;
import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");
        map.put(2, "Mango");
        System.out.println("Map: " + map);
        System.out.println("Value of key 1: " + map.get(1));
        System.out.println("Keys: " + map.keySet());
        System.out.println("Values: " + map.values());
        System.out.println("Entries: " + map.entrySet());

        map.remove(3);
        System.out.println("After remove: " + map);

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("Contains Key 2? " + map.containsKey(2));
        System.out.println("Contains Value Mango? " + map.containsValue("Mango"));
    }
}
