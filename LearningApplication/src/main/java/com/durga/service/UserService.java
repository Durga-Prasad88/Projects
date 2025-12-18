package com.durga.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.durga.entity.User;
import com.durga.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository ur;
	
	public User saveUser(User user) {
		return ur.save(user);
	}

	public Optional<List<User>> getAllUsers() {
		// TODO Auto-generated method stub
		List<User> users= ur.findAll();
		return users.isEmpty() ? Optional.empty(): Optional.of(users);
	}

	public User updateDetails(Integer id, User user) {
		// TODO Auto-generated method stub
		User updateUser= ur.findById(id)
				.orElseThrow(()-> new RuntimeException("User Not Found") );
		updateUser.setuName(user.getuName());
		updateUser.setuEmail(user.getuEmail());
		updateUser.setuAge(user.getuAge());
		return ur.save(updateUser);
	}

	public Optional<User> findUserEmail(String uEmail) {
		// TODO Auto-generated method stub
		Optional<User> findUserByEmail = ur.findByUEmail(uEmail);
		return findUserByEmail;
	}
	
	
	public Optional<User> findUserById(int id){
		Optional<User> user= ur.findById(id);
		return user;
	}
	
	public User deleteUser(int id){
		User user=ur.findById(id).orElseThrow(()-> new RuntimeException("not find"));
		ur.deleteById(id);
	   return user;
	}

}
