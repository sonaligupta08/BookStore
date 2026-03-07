package com.example.BookStore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.BookStore.service.UserService;

@Controller
@RequestMapping("/auth")
public class UserController {
	
	@Autowired
	private UserService userservice;
	
	@GetMapping("/signup")
	public String signupPage() {
		return "signup";
	}
	

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@PostMapping("/signup")
    public String signup(@RequestParam String username, @RequestParam String password) {
    	String result = userservice.signup(username, password);
    	
    	if(result.equals("signup successfull")){
    			return "login";
    	}
    	return "signup";
    }
	
	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password) {
		String result =  userservice.login(username, password);
		
		if(result.equals("login successful")) {
			return "redirect:/book_register";
		}
		return "login";
		
	}
}
