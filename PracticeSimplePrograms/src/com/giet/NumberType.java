package com.giet;

public class NumberType {
    public static int findType(int n) {
        int sum = 0;
                              
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }

        if (sum < n)
            return 1;    // Deficient
        else if (sum == n)
            return 0;    // Perfect
        else
            return -1;   // Abundant
    }
}

