package com.fibonacci;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Fibonacci fib = new Fibonacci();
        int lastDigit = fib.fiboLastDigit(n);

        System.out.println(lastDigit);
    }
}
