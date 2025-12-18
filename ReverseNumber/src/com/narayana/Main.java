package com.narayana;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ReverseNumber rn = new ReverseNumber();
        int result = rn.reverse(n);

        System.out.println(result);
    }
}
