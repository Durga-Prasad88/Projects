package com.narayana;

public class Program2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		for(int i=0;i<=5;i++) {
//			if(i==3) {
//				continue;
//			}
//			System.out.println(i);
//		}
		 
//		int fact =1;
//		for(int i=1;i<=5;i++) {
//		  fact*=i;
//		}
//		System.out.println(fact);
		
//		int[] a=new int[4];
//		a[0]=10;
//		a[2]=11;
//		a[3]=22;
		
//		int[] a= {12,5,2,4};
//		int min=a[0];
//		int max=a[0];
//		for(int i=0;i<a.length;i++) {
//			if(a[i]<min) {
//				min= a[i];
//			}
//			if(a[i]>max) {
//				max=a[i];
//			}
//			
//		}
//		System.out.println(max);
//		System.out.println(min);
		
//		int[][] b= {{1,2,3},
//				{4,5,6},
//				{7,8,9}};
//		for(int i=0;i<b.length;i++) {
//			for(int j=0;j<b[i].length;j++) {
//				System.out.print(b[i][j]+" ");
//			}
//			System.out.println();
//			
//		}
		
		
//		

//		int[] binary= {10,20,30,40,50};
//		int element=409;
//		boolean found=false;
//		int low=0;
//		int high=binary.length-1;
//		while(low<=high) {
//			int mid=(low+high)/2;
//			if(binary[mid]==element) {
//				System.out.println(mid);
//				found=true;
//				break;
//			}
//			else if(binary[mid]>element) {
//				high=mid-1;
//				
//			}
//			else {
//				low=mid+1;
//			}
//		}
//		if(!found) {
//			System.out.println(found);
//		}
				
		
//		int[] bubble= {43,6,4,35,7};
////		for(int i:bubble) {
////			System.out.println(i);
////		}
//		
//		for(int i=0;i<bubble.length-1;i++) {
//			for(int j=0;j<bubble.length-i-1;j++) {
//				if(bubble[j]>bubble[j+1]) {
//				    int temp=bubble[j];
//				bubble[j]=bubble[j+1];
//				bubble[j+1]=temp;
//				}
//			}
//			System.out.println();
//		}
//		for(int i:bubble) {
//			System.out.println(i);
//		}
//		
		
		int[] selection= {43,6,4,35,7};
		for(int i=0;i<=selection.length-1;i++) {
			int min=i;
			for(int j=i+1;j<selection.length;j++) {
				if(selection[min]>selection[j]) {
					min=j;
					
				}
			}
			int temp = selection[i];
			selection[i] = selection[min];
			selection[min] = temp;
			
		}
		for(int i:selection) {
			System.out.println(i);
		}

	}

}
