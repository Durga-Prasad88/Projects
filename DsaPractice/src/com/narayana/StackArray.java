package com.narayana;


class Stack{
	int maxSize;
	int top;
	int[] stack;
	Stack(int size){
		this.maxSize=size;
		stack = new int[maxSize];
		this.top=-1;
	}
	void push(int data) {
		if(top==maxSize-1) {
			System.out.println("Stack Overflow");
		}
		stack[++top]=data;
	}
	
	void display() {
		if(top==-1) {
			System.out.println("stack is empty");
			return;
		}
		for(int i=top;i>=0;i--) {
			System.out.println(stack[i]);
		}
	}
	
	int pop() {
		if(top==-1) {
			System.out.println("there is no elements to pop");
			return -1;
		}
		return stack[--top];
	}

	int peek() {
		if(top==-1) {
			System.out.println("there is no elements to pop");
			return -1;
		}
		return stack[top];
		
		
	}
}

public class StackArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Stack s=new Stack(3);
         s.push(20);
         s.push(29);
         s.push(30);
         
         s.pop();
         s.display();
         System.out.println(s.peek());
         
         
	}

}
