package com.dsa;

import java.util.Arrays;

public class LeftShiftByOne {
	static void LeftRotate(int[] arr,int n) {
		int a=arr[0];
		for(int i=1;i<n;i++) {
			arr[i-1]=arr[i];
		}
		arr[n-1]=a;
	   System.out.println(Arrays.toString(arr));
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		LeftRotate(arr,n);

	}

}
