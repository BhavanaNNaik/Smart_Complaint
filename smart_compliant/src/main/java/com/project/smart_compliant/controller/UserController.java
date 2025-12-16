package com.project.smart_compliant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.smart_compliant.entity.User;
import com.project.smart_compliant.service.UserService;


@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	 private UserService userService;
	
	
	@PostMapping("/register")
	 public User registerUser(@RequestBody User user) {
		 return userService.registerUser(user);
	 }
	
	
	@GetMapping("/{id}")
	public User getById(@PathVariable Long userid) {
		return userService.getById(userid);
	}
	
	@GetMapping
	public List<User> getAllUsers(){
		return userService.getAllUser();
	}
	 
	 

}
