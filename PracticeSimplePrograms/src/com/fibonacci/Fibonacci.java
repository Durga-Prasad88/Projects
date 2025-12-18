package com.fibonacci;

public class Fibonacci {

    public int fiboLastDigit(int n) {
        if (n <= 1) {
            return n;
        }
        return (fiboLastDigit(n - 1) + fiboLastDigit(n - 2)) % 10;
    }
}
