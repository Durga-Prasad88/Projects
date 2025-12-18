package com.narayana;

public class Main {
	
	static void insertion_sort(int[] arr,int n) {
		for(int i=0;i<=n-1;i++) {
			int j=i;
			while(j>0&&arr[j-1]>arr[j]) {
				int temp=arr[j-1];
				arr[j-1]=arr[j];
				arr[j]=temp;
				j--;
			}
		}
		System.out.println();
		System.out.println("sorted array");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {13,46,24,52,20,9};
		int n=arr.length;
		for(int i=0;i<n;i++) {
		System.out.print(arr[i]+" ");
		}
		insertion_sort(arr,n);

	}

}
