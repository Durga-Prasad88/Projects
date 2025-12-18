package com.durga.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
	
@Entity
@Data
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Size(min = 2, max = 10)
	private String uName;
	@NotNull
	@Email(message="Enter correct email")
	private String uEmail;
	private String uPwd;
	@NotNull
	private int uAge;

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(Integer id, @Size(min = 2, max = 10) String uName,
			@NotNull @Email(message = "Enter correct email") String uEmail, String uPwd, int uAge) {
		super();
		this.id = id;
		this.uName = uName;
		this.uEmail = uEmail;
		this.uPwd = uPwd;
		this.uAge = uAge;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public String getuPwd() {
		return uPwd;
	}

	public void setuPwd(String uPwd) {
		this.uPwd = uPwd;
	}

	public int getuAge() {
		return uAge;
	}

	public void setuAge(int uAge) {
		this.uAge = uAge;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", uName=" + uName + ", uEmail=" + uEmail + ", uPwd=" + uPwd + ", uAge=" + uAge + "]";
	}
	
	

	
}
