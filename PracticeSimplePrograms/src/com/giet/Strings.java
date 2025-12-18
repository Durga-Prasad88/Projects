package com.giet;

import java.util.Scanner;

public class Strings {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);
	        String D = sc.next();  

	        int count0 = 0;
	        int count1 = 0;

	    
	        for (int i = 0; i < D.length(); i++) {
	            char ch = D.charAt(i);
	            if (ch == '0')
	                count0++;
	            else if (ch == '1')
	                count1++;
	        }
	        if (count0 == 1 || count1 == 1)
	            System.out.println("Yes");
	        else
	            System.out.println("No");
	}

}
