package com.giet;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int type = NumberType.findType(num);
        if (type == 0)
            System.out.println(num + " is a perfect number");
        else if (type == 1)
            System.out.println(num + " is a deficient number");
        else
            System.out.println(num + " is an abundant number");
    }
}

