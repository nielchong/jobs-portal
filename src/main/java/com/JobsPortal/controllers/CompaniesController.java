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

import com.JobsPortal.entities.Companies;
import com.JobsPortal.security.CompaniesPrincipal;
import com.JobsPortal.services.CompaniesService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CompaniesController {

	@Autowired(required = false)
	private CompaniesService companiesService;
	
	private boolean onlyNumbers(String s) {
	    String numbers = "[0-9 ]+";
	    return s.matches(numbers);
	}
	
	private boolean onlyNumbersAndLetters(String s) {
	    String numbersAndLetters = "[a-zA-Z0-9 ,]+";
	    return s.matches(numbersAndLetters);
	}
	
	@GetMapping("/register-company")
	public String goToCompanyRegistrationPage(Model model) {

		model.addAttribute("companies", new Companies());
		
		return "company_registration_form";
	}
	
	@PostMapping("/register-company")
	public String registerNewCompany(Companies companies, Model model) {

		List<String> errorMessages = new ArrayList<>();
		
	    if (StringUtils.isEmpty(companies.getUsername()))
	    {
	        errorMessages.add("Username field cannot be empty.");
	    }
	    
	    if (StringUtils.isEmpty(companies.getPassword()))
	    {
	        errorMessages.add("Password field cannot be empty.");
	    }
	    
	    if (StringUtils.isEmpty(companies.getName()))
	    {
	        errorMessages.add("Company name field cannot be empty.");
	    }
	    
	    if ((companies.getContactNumber().length() > 15 || companies.getContactNumber().length() < 7) && !companies.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number cannot exceed 15 digits or be less than 7 digits.");     
	    }
	    
	    if (!onlyNumbers(companies.getContactNumber()) && !companies.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number can contain only numbers. Please use only numbers.");
	    }
	    
	    if (!onlyNumbersAndLetters(companies.getAddress()) && !companies.getAddress().isEmpty())
	    {
	    	errorMessages.add("Address can contain only numbers, letters and commas. Please use only numbers, letters and commas.");     
	    }
		  
	    if (!errorMessages.isEmpty())
	    {
	        model.addAttribute("errorMessages", errorMessages);
	        return "company_registration_form";
	    }
	    
	    if (companiesService.registerCompanies(companies))
	    {
	    	return "redirect:/company-login";
	    }
	    
	    else
	    {
	    	String errorMessage = "Username has been taken. Please select another username.";
	    	model.addAttribute("errorMessage",errorMessage);
	    	return "company_registration_form";
	    }
	    
		
	}
		
	@GetMapping("/company-profile")
	public String goToProfilePage(@AuthenticationPrincipal CompaniesPrincipal principal, Model model) {
		
		String username = principal.getUsername();
		
		Companies companies = companiesService.getExistingUserInfo(username);
		
		model.addAttribute("companies", companies);
		
		return "company_profile";
	}
	
	@GetMapping("/company-update")
	public String goToUpdateCompanyPage(Model model,@AuthenticationPrincipal CompaniesPrincipal principal) {
		
		String username = principal.getUsername();
		
		Companies companies = companiesService.getExistingUserInfo(username);
		
		model.addAttribute("companies", companies);
		
		return "company_update";
		
	}
	
	@PostMapping("/company-update")
	public String updateCompany(Model model, @ModelAttribute Companies updatedCompanies, @AuthenticationPrincipal CompaniesPrincipal principal) {

		List<String> errorMessages = new ArrayList<>();
		
		if ((updatedCompanies.getContactNumber().length() > 15 || updatedCompanies.getContactNumber().length() < 7) && !updatedCompanies.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number cannot exceed 15 digits or be less than 7 digits.");     
	    }
	    
	    if (!onlyNumbers(updatedCompanies.getContactNumber()) && !updatedCompanies.getContactNumber().isEmpty())
	    {
	    	errorMessages.add("Contact number can contain only numbers. Please use only numbers.");
	    }
	    
	    if (!onlyNumbersAndLetters(updatedCompanies.getAddress())&& !updatedCompanies.getAddress().isEmpty())
	    {
	    	errorMessages.add("Address can contain only numbers, letters and commas. Please use only numbers, letters and commas.");     
	    }
	    
	    if (!errorMessages.isEmpty())
	    {
	        model.addAttribute("errorMessages", errorMessages);
	        return "company_update";
	    }
		
		String username = principal.getUsername();
		
		Companies companies = companiesService.getExistingUserInfo(username);
		
		companiesService.updateCompanies(companies,updatedCompanies);
		
		return "redirect:/company-profile";
		
	}
	
	@GetMapping("/company-login")
	public String goToCompanyLoginPage() {
		
		return "company_login";
		
	}
	
	@GetMapping("/job-seeker-view-company-list")
	public String goToCompanyListPage(Model model) {
		
		List<Companies> companies = companiesService.getAllCompanies();
		
		model.addAttribute("companies",companies);
		
		return "company_list";
		
	}
		
	@GetMapping("/company-home")
	public String goToHomePage(HttpSession session) {	
		
		return "company_home";
		
	}
}
