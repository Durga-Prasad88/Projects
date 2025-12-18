package com.giet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giet.entity.User;

public interface UserRepository extends JpaRepository<User,Integer> {
	

}
