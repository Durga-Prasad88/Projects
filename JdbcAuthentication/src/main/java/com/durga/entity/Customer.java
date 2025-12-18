package com.durga.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Customer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer cid;
	private String cname;
	private String cemail;
	private Double cphone;
	private String cpwd;
	
	private String role;
	
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Customer(Integer cid, String cname, String cemail, Double cphone, String cpwd, String role) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.cemail = cemail;
		this.cphone = cphone;
		this.cpwd = cpwd;
		this.role = role;
	}

	public Integer getCid() {
		return cid;
	}

	public void setCid(Integer cid) {
		this.cid = cid;
	}

	public String getCname() {
		return cname;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}

	public String getCemail() {
		return cemail;
	}

	public void setCemail(String cemail) {
		this.cemail = cemail;
	}

	public Double getCphone() {
		return cphone;
	}

	public void setCphone(Double cphone) {
		this.cphone = cphone;
	}

	public String getCpwd() {
		return cpwd;
	}

	public void setCpwd(String cpwd) {
		this.cpwd = cpwd;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", cname=" + cname + ", cemail=" + cemail + ", cphone=" + cphone + ", cpwd="
				+ cpwd + ", role=" + role + "]";
	}
	
}
