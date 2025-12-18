package com.arrayintro;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> usernames = new ArrayList<String>();
        String choice = "y";
        int count = 1;

        while (choice.equalsIgnoreCase("y")) {
            System.out.println("Enter the username " + count);
            String name = sc.nextLine();
            usernames.add(name);

            System.out.println("Do you want to continue?(y/n)");
            choice = sc.nextLine();
            count++;
        }

        System.out.println("The Names entered are:");
        for (String user : usernames) {
            System.out.println(user);
        }

        sc.close();
    }
}

