package com.stall;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name of the stall category:");
        String name = sc.nextLine();

        System.out.println("Enter the details of the stall category:");
        String detail = sc.nextLine();

        System.out.println("Using Default Constructor");
        StallCategory stall1 = new StallCategory();
        stall1.setName(name);
        stall1.setDetail(detail);
        stall1.display();

        System.out.println("Using Parameterised Constructor");
        StallCategory stall2 = new StallCategory(name, detail);
        stall2.display();

        sc.close();
    }
}
