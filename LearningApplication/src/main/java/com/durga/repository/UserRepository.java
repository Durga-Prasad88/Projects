package com.durga.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.durga.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{
	
	public Optional<User> findByUEmail(String uEmail);
	
 
}
