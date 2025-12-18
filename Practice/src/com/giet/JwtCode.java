package com.giet;

public class JwtCode {

	public static void main(String[] args) {
	    JwtUtils jwt = new JwtUtils();
	    String token = jwt.generateSystemToken();
	    System.out.println(token);
	}

}
