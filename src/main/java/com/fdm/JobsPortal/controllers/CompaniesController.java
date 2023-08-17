package com.fdm.JobsPortal.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fdm.JobsPortal.entities.Companies;
import com.fdm.JobsPortal.entities.Listings;
import com.fdm.JobsPortal.security.CompaniesPrincipal;
import com.fdm.JobsPortal.services.CompaniesService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CompaniesController {

	@Autowired
	private CompaniesService companiesService;

	@GetMapping("/register-company")
	public String goToCompanyRegistrationPage(Model model) {

		model.addAttribute("companies", new Companies());
		
		return "company_registration_form";
	}
	
	@PostMapping("/register-company")
	public String registerNewCompany(Companies companies,@RequestParam(required=false) boolean usernameTaken, Model model) {

		if (companiesService.registerCompanies(companies)) {
			return "redirect:/company-login";
		} else {
			usernameTaken = true;
			model.addAttribute("usernameTaken", usernameTaken);			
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
	public String updateCompany(@ModelAttribute Companies updatedCompanies, @AuthenticationPrincipal CompaniesPrincipal principal) {

		String username = principal.getUsername();
		
		Companies companies = companiesService.getExistingUserInfo(username);
		
		companiesService.updateCompanies(companies,updatedCompanies);
		
		return "redirect:/company-profile";
		
	}
	
	@GetMapping("/company-login")
	public String goToCompanyLoginPage() {
		
		return "company_login";
		
	}
	
	@GetMapping("/company-list")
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
