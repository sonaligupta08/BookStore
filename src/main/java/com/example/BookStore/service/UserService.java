package com.example.BookStore.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookStore.entity.User;
import com.example.BookStore.repository.UserRepository;

@Service
public class UserService {
    
	@Autowired
	private UserRepository userRepository;
	
	public String signup(String username, String password) {
		
		Optional<User> existingUser = userRepository.findByUsername(username);
		
		if(existingUser.isPresent()) {
			return "user already exists";
		}
		
		if(password.length() < 5) {
			return "password should be greater than 5 characters";
		}
		if(!password.matches(".*[!@#$%^&*()].*")) {
			return "password should contain special character";
		}
		
		User user = new User();
		user.setUsername(username);
		user.setPassword(password);
		
		userRepository.save(user);
		return "signup successfull";
	}
	
	public String login(String username, String password) {
		
		Optional<User> user = userRepository.findByUsername(username);
		
		 if (user.isPresent() && user.get().getPassword().equals(password)){
			 return "login successful";
		 }
		 return "something went wrong";
	}
}
