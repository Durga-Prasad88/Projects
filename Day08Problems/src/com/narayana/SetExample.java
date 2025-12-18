package com.narayana;

import java.util.HashSet;
import java.util.Set;

public class SetExample {
    public static void main(String[] args) {
        Set<String> fruits = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple");

        System.out.println("Fruits Set: " + fruits);
        System.out.println("Size: " + fruits.size());
        System.out.println("Contains Mango? " + fruits.contains("Mango"));

        fruits.remove("Banana");
        System.out.println("After remove: " + fruits);

        System.out.println("Iterating Set:");
        for (String f : fruits) {
            System.out.println(f);
        }

        fruits.clear();
        System.out.println("Is Empty? " + fruits.isEmpty());
    }
}

