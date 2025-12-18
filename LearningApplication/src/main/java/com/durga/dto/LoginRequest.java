package com.durga.dto;

public class LoginRequest {
	
	private String email;
	private String pwd;
	
	private String role;
	
	public LoginRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LoginRequest(String email, String pwd, String role) {
		super();
		this.email = email;
		this.pwd = pwd;
		this.role= role;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "LoginRequest [email=" + email + ", pwd=" + pwd + "role="+ role +"]";
	}
	
}