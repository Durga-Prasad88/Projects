package com.narayana;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

interface Abstract {
	void display();
	public static void main(String[] args) {
		System.out.println("durga");
		Map<Integer,String> m=new TreeMap<>();
		m.put(2,"durga");
		m.put(3,"fyhtf");	
		m.put(1,"fyhtf");
		m.get(2);
		int i=Collections.frequency( m.values(),"fyhtf");
	
		System.out.println(m.containsKey(2));
		System.out.println(m.containsValue("durga"));
		System.out.println(i);
	}
	
}
