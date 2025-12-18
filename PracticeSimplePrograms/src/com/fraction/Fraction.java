package com.fraction;

public class Fraction {

    public int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    public void printValue(int numerator, int denominator) {
        int common = gcd(numerator, denominator);
        numerator = numerator / common;
        denominator = denominator / common;

        int whole = numerator / denominator;
        int remainder = numerator % denominator;
        
        if (remainder == 0) {
            System.out.println(whole);
        } else if (whole == 0) {
            System.out.println(remainder + "/" + denominator);
        } else {
            System.out.println(whole + " " + remainder + "/" + denominator);
        }
    }
}
