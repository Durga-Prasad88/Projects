package com.giet;

public class PrimePosition {

	public static void main(String[] args) {
		int a=7;
		boolean isPrime=false;
		int position=0;
		for(int i=1;i<=a;i++) {
			int count=0;
			for(int j=1;j<=i;j++) {
				if(i%j==0) {
					count++;
				}
			}
			if(count==2) {
				position++;
			}
			
			if(a==i) {
			 isPrime=true;
			 break;
			}
		}
		if(isPrime) {
			System.out.println(a +" "+position);
		}
		

	}

}
