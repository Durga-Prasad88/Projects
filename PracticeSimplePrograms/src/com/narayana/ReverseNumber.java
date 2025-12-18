package com.narayana;

public class ReverseNumber {
    public int reverseNumber(int n, int rev) {
       
        if (n == 0)
            return rev;
        
        int digit = n % 10;
        rev = rev * 10 + digit;
        return reverseNumber(n / 10, rev);
    }
}
