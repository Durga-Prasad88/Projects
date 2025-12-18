package com.narayana;

import java.util.Scanner;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class Linked{
     Node head;
     void insert(int data) {
    	 Node newNode=new Node( data);
    	 if(head==null) {
    		 head =newNode;
    		 return;
    	 }
    	 Node current=head;
    	 while(current.next!=null) {
    		 current=current.next;
    	 }
    	 current.next=newNode;
     }
     
     void display() {
    	 Node current=head;
    	 while(current!=null) {
    		 System.out.print(current.data+"->");
    		 current=current.next;
    		 
    	 } 
    	 if(current==null) {
    		 System.out.print("null");
    	 }
     }
     void delete(int data) {
    	 Node current =head;
    	 if(current==null) {
    		 return;
    	 }
    	 
    	 if(current.data==data) {
    		 current=current.next;
    		 return;
    	 }
    	 while (current.next != null && current.next.data != data) {
             current = current.next;
         }

         if (current.next != null) {
             current.next = current.next.next;
         }
     }
     
     void search(int data) {
    	 Node current=head;
    	 if(current.data==data) {
    		 System.out.println(current.data);
    	 }
    	 while(current.next!=null) {
    		 if(current.data==data) {
    			 System.out.println("found the node: "+current.data);
    		 }
    		 current=current.next;
    	 }
     }
}
public class LinkedList {
     public static void main(String[] args) {
    	 Scanner sc=new Scanner(System.in);
    	 Linked list=new Linked();
    	 int option;
		 do {
             System.out.println("\n=== Linked List Menu ===");
             System.out.println("1. Insert");
             System.out.println("2. Display");
             System.out.println("3. Delete");
             System.out.println("4. Search");
             System.out.println("5. Exit");
             System.out.print("Enter your choice: ");
             option=sc.nextInt();
             switch(option) {
             
            case 1: System.out.println("inser the value");
            	int a=sc.nextInt();
        		     list.insert(a);
        		     break;
        	 
            case 2: System.out.println(" Display");	
            list.display();
            break;
            
            case 3:System.out.println("Deleted");
                   int d=sc.nextInt();
                   list.delete(d);
            case 4: System.out.println("Search"); 
                   int s=sc.nextInt();
                   list.search(s);
            
            default:
                System.out.println("Invalid choice! Try again.");
            
        	 }
    	 
     }while(option!=5);
}
}