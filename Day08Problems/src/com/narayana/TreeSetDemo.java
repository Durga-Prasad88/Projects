package com.narayana;
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<String> names = new TreeSet<>();
        names.add("Nani");
        names.add("Anil");
        names.add("Bhanu");
        names.add("Anil");

        System.out.println("TreeSet (Sorted): " + names);
        System.out.println("First: " + names.first());
        System.out.println("Last: " + names.last());
        System.out.println("HeadSet (<Bhanu): " + names.headSet("Bhanu"));
        System.out.println("TailSet (>=Bhanu): " + names.tailSet("Bhanu"));
    }
}
