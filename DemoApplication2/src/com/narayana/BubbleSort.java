package com.narayana;

public class BubbleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {9,1,6,3,5};
		System.out.println("Unsorted array");
		for(int i:arr) {
			System.out.print(i+"  ");
		}
		System.out.println();
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp= arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("Sorte array");
		for(int num:arr) {
			System.out.print(num+" ");
		}

	}

}
