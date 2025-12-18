package com.durga.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.durga.entity.Admin;
import com.durga.repository.AdminRepository;

@Service
public class AdminService {
	
	@Autowired
	private AdminRepository ar;
	
	public Admin addAdmin(Admin admin) {
		Admin saveAdmin= ar.save(admin);
		return saveAdmin;
	}
	
	public List<Admin> getAllAdmins(){
		List<Admin> allAdmins=ar.findAll();
		return allAdmins;
	}
	
	public Optional<Admin> getAdminById(int id) {
		return ar.findById(id);
	}
	
	
	
	

}
