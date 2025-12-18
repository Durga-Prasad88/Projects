package com.narayana;
public class ReverseNumber {

    public int reverse(int n) {
        return reverseHelper(n, 0);
    }

    private int reverseHelper(int n, int rev) {

        if (n == 0)
            return rev;

        rev = rev * 10 + n % 10;

        return reverseHelper(n / 10, rev);
    }
}
