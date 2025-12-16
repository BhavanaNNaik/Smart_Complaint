package com.project.smart_compliant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.smart_compliant.entity.User;
import com.project.smart_compliant.enums.Role;
import com.project.smart_compliant.repository.UserRepository;


@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;

	public User registerUser(User user) {
		user.setRole(Role.CITIZEN);
		return userRepository.save(user);
	}

	public User getById(Long userid) {
		
		return userRepository.findById(userid)
				.orElseThrow(()->new RuntimeException("User not found"));
	}

	public List<User> getAllUser() {
		return userRepository.findAll();
	}
	
	

}
