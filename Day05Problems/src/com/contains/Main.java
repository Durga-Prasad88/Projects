package com.contains;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> hallList = new ArrayList<String>();

        System.out.println("Enter the number of halls:");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter the Hall Name " + i);
            String hallName = sc.nextLine();
            hallList.add(hallName);
        }

        System.out.println("Enter the hall name to be searched:");
        String searchName = sc.nextLine();

        if (hallList.contains(searchName)) {
            int position = hallList.indexOf(searchName);
            System.out.println(searchName + " hall is found in the list at position " + position);
        } else {
            System.out.println(searchName + " hall is not found");
        }

        sc.close();
    }
}
