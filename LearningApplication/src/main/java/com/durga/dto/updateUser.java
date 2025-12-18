package com.durga.dto;

public class updateUser {
	private String uName;
	private String uEmail;
	private Integer uAge;
	public updateUser() {
		super();
		// TODO Auto-generated constructor stub
	}
	public updateUser(String uName, String uEmail, Integer uAge) {
		super();
		this.uName = uName;
		this.uEmail = uEmail;
		this.uAge = uAge;
	}
	public String getuName() {
		return uName;
	}
	public void setuName(String uName) {
		this.uName = uName;
	}
	public String getuEmail() {
		return uEmail;
	}
	public void setuEmail(String uEmail) {
		this.uEmail = uEmail;
	}
	public Integer getuAge() {
		return uAge;
	}
	public void setuAge(Integer uAge) {
		this.uAge = uAge;
	}
	@Override
	public String toString() {
		return "updateUser [uName=" + uName + ", uEmail=" + uEmail + ", uAge=" + uAge + "]";
	}
	

}
