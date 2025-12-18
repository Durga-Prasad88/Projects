package com.narayana;

interface A {
    void show();
}
interface B {
    void show();
}
class C implements A, B {
    public void show() { 
        System.out.println("Implemented show() from both interfaces.");
    }
}
public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C obj = new C();
        obj.show();
	}
}
