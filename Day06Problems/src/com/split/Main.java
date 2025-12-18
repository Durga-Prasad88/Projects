package com.split;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the details of the Item type:");
        String input = sc.nextLine();
        
        String[] details = input.split(",");
       
        String name = details[0];
        double deposit = Double.parseDouble(details[1]);
        double costPerDay = Double.parseDouble(details[2]);
       
        ItemType item = new ItemType(name, deposit, costPerDay);
        
        System.out.println("The entered item type is:");
        item.display();
        
        sc.close();
    }
}
