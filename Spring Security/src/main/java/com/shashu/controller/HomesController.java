package com.shashu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomesController {
	
	@GetMapping("/home")
	public String GetHome()
	{
		return"home";
		
	}
	

	@GetMapping("/admin/home")
	public String GetHomeAdmin()
	{
		return"admin_home";
		
	}
	
	@GetMapping("/user/home")
	public String GetHomeUser()
	{
		return"user_home";
		
	}
	
	

	    @GetMapping("/login")
	    public String login() {
	        return "custome_login";
	    }
	

}
