package com.giet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.giet.entity.UserData;

@Repository
public interface UserRepository extends JpaRepository<UserData,Integer> {

}
