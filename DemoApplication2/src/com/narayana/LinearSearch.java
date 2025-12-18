package com.narayana;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {13,53,2,7,23};
		int element=2;
		boolean found= false;
		 for(int i=0;i<=arr.length-1;i++) {
			 if(arr[i]==element) {
				 System.out.println("element found");
				 found=true;
				 break;
			 }
		 }
		 if(!found) {
			 System.out.println("element is not found");
		 }
		
		}
}
