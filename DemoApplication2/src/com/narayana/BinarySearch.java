package com.narayana;

public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("binary search");
		
		int[] arr= {10,20,30,40,50,60};
		int element=1000;
		int low=0;
		int high=arr.length-1;
		boolean found=false;
		while(low<=high) {
			int mid=(low+high)/2;
			if(arr[mid]==element) {
				System.out.println("found");
				found=true;
				break;
			}
			else if(arr[mid]<element) {
				low=mid+1;
			}
			else {
				high=mid-1;
			}
		}
		if(!found) {
			System.out.println("element is not found");
		}

	}

}
