package com.fraction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numerator = sc.nextInt();
        int denominator = sc.nextInt();

        Fraction obj = new Fraction();
        obj.printValue(numerator, denominator);
    }
}
