package com.shashu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shashu.entityes.User;
import com.shashu.reposity.UserRepo;

@RestController
public class RegisterController {


	@Autowired
	UserRepo repo;
	@Autowired
	PasswordEncoder encoder;
	
	@PostMapping("/register/user")
	public User getUserRegister(@RequestBody User user)
	{
		user.setPassword(encoder.encode(user.getPassword()));
	     return	repo.save(user);
	}
}
