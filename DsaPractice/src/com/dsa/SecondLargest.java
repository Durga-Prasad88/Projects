package com.dsa;

import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1, 2, 4, 7, 7, 5};
	    Arrays.sort(arr);
	    int small=arr[0];
	    int large=arr[arr.length-1];
	    int sec=arr[0];
	    System.out.println(large);
	    for(int i=arr.length-1;i>=0;i--) {
	    	if(arr[i]<large) {
	    		sec=arr[i];
	    		break;
	    	}
	    }
	    for(int i=0;i<=arr.length-1;i++) {
	    	if(small<arr[i]) {
	    		small=arr[i];
	    		break;
	    	}
	    }
	    System.out.println(small);
	    System.out.println(sec);

	}

}
