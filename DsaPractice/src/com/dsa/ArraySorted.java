package com.dsa;
//Check if the array is sorted or not
public class ArraySorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr={1, 2, 3, 4, 5};
		int n=arr.length;
		boolean sort=true;
		for(int i=1;i<n;i++) {
			if(arr[i-1]>arr[i]) {
				sort=false;
				break;
			}
		}
		if(sort) {
			System.out.println("Array is sorted");
		}
		else {
		System.out.println("Array is not sorted");
		}

	}

}
