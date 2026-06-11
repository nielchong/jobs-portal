package com.JobsPortal.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.thymeleaf.util.StringUtils;

import com.JobsPortal.entities.JobSeekers;
import com.JobsPortal.security.JobSeekersPrincipal;
import com.JobsPortal.services.JobSeekersService;

import jakarta.servlet.http.HttpSession;

@Controller
public class JobSeekersController {

	@Autowired(required = false)
	private JobSeekersService jobSeekersService;
		
	private boolean onlyLetters(String s) {
	    String letters = "^[a-zA-Z ]+$";
	    return s.matches(letters);
	}
	
	private boolean onlyNumbers(String s) {
	    String numbers = "[0-9 ]+";
	    return s.matches(numbers);
	}
	
	private boolean onlyNumbersAndLetters(String s) {
	    String numbersAndLetters = "[a-zA-Z0-9 ,]+";
	    return s.matches(numbersAndLetters);
	}
	
	@GetMapping("/register-job-seeker")
	public String goToJobSeekersRegistrationPage(Model model) {

		model.addAttribute("jobSeekers", new JobSeekers());
		
		return "job_seeker_registration_form";
	}

	@PostMapping("/register-job-seeker")
	public String registerNewJobSeeker(JobSeekers jobSeekers, Model model) {

		List<String> errorMessages = new ArrayList<>();
		
	    if (StringUtils.isEmpty(jobSeekers.getUsername()))
	    {
	        errorMessages.add("Username field cannot be empty.");
	    }
	    
	    if (StringUtils.isEmpty(jobSeekers.getPassword()))
	    {
	        errorMessages.add("Password field cannot be empty.");
	    }
	    
	    if (StringUtils.isEmpty(jobSeekers.getFirstName()))
	    {
	        errorMessages.add("First name field cannot be empty.");
	    }
	    
	    if (!onlyLetters(jobSeekers.getFirstName()) && !jobSeekers.getFirstName().isEmpty())
	    {
	    	errorMessages.add("First name can contain only letters. Please use only letters.");
	    }
	    
	    if (!onlyLetters(jobSeekers.getLastName()) && !jobSeekers.getLastName().isEmpty())
	    {
	    	errorMessages.add("Last name can contain only letters. Please use only letters.");
	    }
	    
	    if ((jobSeekers.getContactNumber().length() > 15 || jobSeekers.getContactNumber().length() < 7) && !jobSeekers.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number cannot exceed 15 digits or be less than 7 digits.");	        
	    }
	    
	    if (!onlyNumbers(jobSeekers.getContactNumber()) && !jobSeekers.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number can contain only numbers. Please use only numbers.");
	    }
	    
	    if (!onlyNumbersAndLetters(jobSeekers.getAddress()) && !jobSeekers.getAddress().isEmpty())
	    {
	    	errorMessages.add("Address can contain only numbers, letters and commas. Please use only numbers, letters and commas.");     
	    }
		
	    if (!errorMessages.isEmpty()) {
	        model.addAttribute("errorMessages", errorMessages);
	        return "job_seeker_registration_form";
	    }
	    
	    if (jobSeekersService.registerJobSeekers(jobSeekers))
	    {
	    	return "redirect:/job-seeker-login";    	
	    }
		
	    else
	    {
	    	String errorMessage = "Username has been taken. Please select another username.";
	    	model.addAttribute("errorMessage",errorMessage);
	    	return "job_seeker_registration_form";
	    }

	}
		
	@GetMapping("/job-seeker-profile")
	public String goToProfilePage(Model model,@AuthenticationPrincipal JobSeekersPrincipal principal) {
		
		String username = principal.getUsername();
		
		JobSeekers jobSeekers = jobSeekersService.getExistingUserInfo(username);
		
		model.addAttribute("jobSeekers", jobSeekers);
		
		return "job_seeker_profile";
	}
	
	@GetMapping("/job-seeker-login")
	public String goToJobSeekerLoginPage()
	{		
		return "job_seeker_login";		
	}
	
	@GetMapping("/job-seeker-update")
	public String goToUpdateJobSeekerPage(Model model,@AuthenticationPrincipal JobSeekersPrincipal principal) {
		
		String username = principal.getUsername();
		
		JobSeekers jobSeekers = jobSeekersService.getExistingUserInfo(username);
		
		model.addAttribute("jobSeekers", jobSeekers);
		
		return "job_seeker_update";
		
	}
	
	@PostMapping("/job-seeker-update")
	public String updateJobSeeker(Model model,@ModelAttribute JobSeekers updatedJobSeekers, @AuthenticationPrincipal JobSeekersPrincipal principal) {
		
		List<String> errorMessages = new ArrayList<>();
				
	    if (!onlyLetters(updatedJobSeekers.getFirstName()) && !updatedJobSeekers.getFirstName().isEmpty())
	    {
	    	errorMessages.add("First name can contain only letters. Please use only letters.");
	    }
	    
	    if (!onlyLetters(updatedJobSeekers.getLastName()) && !updatedJobSeekers.getLastName().isEmpty())
	    {
	    	errorMessages.add("Last name can contain only letters. Please use only letters.");
	    }
	    
	    if ((updatedJobSeekers.getContactNumber().length() > 15 || updatedJobSeekers.getContactNumber().length() < 7) && !updatedJobSeekers.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number cannot exceed 15 digits or be less than 7 digits.");	        
	    }
	    
	    if (!onlyNumbers(updatedJobSeekers.getContactNumber())&& !updatedJobSeekers.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number can contain only numbers. Please use only numbers.");
	    }
	    
	    if (!onlyNumbersAndLetters(updatedJobSeekers.getAddress()) && !updatedJobSeekers.getAddress().isEmpty())
	    {
	    	errorMessages.add("Address can contain only numbers, letters and commas. Please use only numbers, letters and commas.");     
	    }
	    
	    if (!errorMessages.isEmpty()) {
	        model.addAttribute("errorMessages", errorMessages);
	        return "job_seeker_update";
	    }
	    
		String username = principal.getUsername();
		
		JobSeekers jobSeekers = jobSeekersService.getExistingUserInfo(username);
		
		jobSeekersService.updateJobSeekers(jobSeekers,updatedJobSeekers);
		
		return "redirect:/job-seeker-profile";
		
	}
		
	@GetMapping("/company-view-job-seeker-list")
	public String goToJobSeekerListPage(Model model) {
		
		List<JobSeekers> jobSeekers = jobSeekersService.getAllJobSeekers();
		
		model.addAttribute("jobSeekers",jobSeekers);
		
		return "job_seeker_list";
		
	}
	
	@GetMapping("/job-seeker-home")
	public String goToHomePage(HttpSession session) {	
		
		return "job_seeker_home";
		
	}
}
