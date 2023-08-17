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
import com.fdm.JobsPortal.entities.JobSeekers;
import com.fdm.JobsPortal.security.JobSeekersPrincipal;
import com.fdm.JobsPortal.services.JobSeekersService;

import jakarta.servlet.http.HttpSession;

@Controller
public class JobSeekersController {

	@Autowired
	private JobSeekersService jobSeekersService;
		
	@GetMapping("/register-job-seeker")
	public String goToJobSeekersRegistrationPage(Model model) {

		model.addAttribute("jobSeekers", new JobSeekers());
		
		return "job_seeker_registration_form";
	}

	@PostMapping("/register-job-seeker")
	public String registerNewJobSeeker(JobSeekers jobSeekers,@RequestParam(required=false) boolean usernameTaken, Model model) {

		if (jobSeekersService.registerJobSeekers(jobSeekers)) {
			return "redirect:/job-seeker-login";
		} else {
			usernameTaken = true;
			model.addAttribute("usernameTaken", usernameTaken);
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
	public String goToJobSeekerLoginPage() {
		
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
	public String updateJobSeeker(@ModelAttribute JobSeekers updatedJobSeekers, @AuthenticationPrincipal JobSeekersPrincipal principal) {

		String username = principal.getUsername();
		
		JobSeekers jobSeekers = jobSeekersService.getExistingUserInfo(username);
		
		jobSeekersService.updateJobSeekers(jobSeekers,updatedJobSeekers);
		
		return "redirect:/job-seeker-profile";
		
	}
		
	@GetMapping("/job-seeker-list")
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
