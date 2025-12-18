package com.narayana;

public class Methods {
	static void print(int a) {
		if(a==0) return;
		
		print(a-1);
		System.out.println(a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		print(3);
		
	}

}
