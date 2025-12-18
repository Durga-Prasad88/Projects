package com.durga.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Admin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String adName;
	private String adEmail;
	private String adPwd;
	private Integer adAge;
	public Admin() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Admin(Integer id, String adName, String adEmail, String adPwd, Integer adAge) {
		super();
		this.id = id;
		this.adName = adName;
		this.adEmail = adEmail;
		this.adPwd = adPwd;
		this.adAge = adAge;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getAdName() {
		return adName;
	}
	public void setAdName(String adName) {
		this.adName = adName;
	}
	public String getAdEmail() {
		return adEmail;
	}
	public void setAdEmail(String adEmail) {
		this.adEmail = adEmail;
	}
	public String getAdPwd() {
		return adPwd;
	}
	public void setAdPwd(String adPwd) {
		this.adPwd = adPwd;
	}
	public Integer getAdAge() {
		return adAge;
	}
	public void setAdAge(Integer adAge) {
		this.adAge = adAge;
	}
	@Override
	public String toString() {
		return "Admin [id=" + id + ", adName=" + adName + ", adEmail=" + adEmail + ", adPwd=" + adPwd + ", adAge="
				+ adAge + "]";
	}
	
	
}
