package com.dsa;

import java.util.Arrays;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {0,0,1,1,2,2,3,3,4};
		System.out.print(arr[0]+" ");
		for(int i=1;i<arr.length;i++) {	
				if(arr[i]!=arr[i-1]) {
					System.out.print(arr[i]+" ");
				}
		}
		

	}

}
