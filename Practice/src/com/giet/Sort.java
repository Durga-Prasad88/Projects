package com.giet;

import java.util.Arrays;

public class Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {12,5,35,7,4};
//		Arrays.sort(arr);
//		System.out.println(Arrays.toString(arr)+" "+arr[arr.length-1]);
		
		int large=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(large<arr[i]) {
				large=arr[i];
			}
		}
		System.out.println(large);
		

	}

}
