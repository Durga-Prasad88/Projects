package com.giet;

public class ClosestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=13, m=4;
		int i;
		for(i=m;i<n;i++) {
			if(i%m==0) {
				return;
			}
		}
		if(i<n) {
			System.out.println(i);
		}

	}

}
