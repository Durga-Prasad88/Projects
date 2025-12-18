package com.giet;

public class Demo{
	static int fibb(int a) {
		if(a==0) {
			return 0;
		}
		if(a==1) {
			return 1;
		}
		return fibb(a-1)+fibb(a-2);
		
	}
	public static void main(String[] args) {
		new Demo();
		int a=4;
		for(int i=0;i<=a;i++) {
		System.out.print(fibb(i)+" ");
		}
		
		
	}
}
