package com.narayana;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ReverseNumber obj = new ReverseNumber();
        int result = obj.reverseNumber(n, 0);  

        System.out.println(result);
    }
}
