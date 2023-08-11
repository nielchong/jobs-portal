package com.fdm.JobsPortal.controllers;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class JobsPortalController {

	@GetMapping("/")
	public String goToIndexPage() {

		return "index";
		
	}

	@GetMapping("/login")
	public String goToLoginPage() {
		
		return "login";
		
	}
	
	@GetMapping("/logout")
	public String logUserOut(HttpSession session) {
		
		session.invalidate();
		
		return "redirect:/login";
	}
	
}
