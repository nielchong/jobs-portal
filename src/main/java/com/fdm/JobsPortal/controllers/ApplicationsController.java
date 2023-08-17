package com.fdm.JobsPortal.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdm.JobsPortal.entities.Applications;
import com.fdm.JobsPortal.entities.Companies;
import com.fdm.JobsPortal.entities.JobSeekers;
import com.fdm.JobsPortal.entities.Listings;
import com.fdm.JobsPortal.security.CompaniesPrincipal;
import com.fdm.JobsPortal.security.JobSeekersPrincipal;
import com.fdm.JobsPortal.services.ApplicationsService;
import com.fdm.JobsPortal.services.CompaniesService;
import com.fdm.JobsPortal.services.JobSeekersService;
import com.fdm.JobsPortal.services.ListingsService;

@Controller
public class ApplicationsController {

	@Autowired
	private ApplicationsService applicationsService;
	
	@Autowired
	private ListingsService listingsService;
	
	@Autowired
	private JobSeekersService jobSeekersService;
	
	@Autowired
	private CompaniesService companiesService;
	
	@GetMapping("/job-seeker-applications")
	public String viewApplications(Model model,@AuthenticationPrincipal JobSeekersPrincipal principal) {

        String username = principal.getUsername();
        JobSeekers jobSeekers = jobSeekersService.getExistingUserInfo(username);
		Long jobSeekerID = (long)jobSeekers.getJobSeekerID();
        
		List<Applications> applications = applicationsService.findApplicationsByJobSeekerId(jobSeekerID);
		
		model.addAttribute("applications", applications);
		return "job_seeker_applications";
		
	}
	
	@GetMapping("/company-applications")
	public String goToCompanyApplicationsPage(Model model,@AuthenticationPrincipal CompaniesPrincipal principal) {
		
		String username = principal.getUsername();
        Companies companies = companiesService.getExistingUserInfo(username);
		Long companyID = (long)companies.getCompaniesID();
		
		List<Applications> applications = applicationsService.findCompanyPendingApplications(companyID);
		
		model.addAttribute("applications",applications);
		
		return "company_applications";
		
	}
	
@RestController
public class RestApplicationsController {

	@PostMapping("/job-seeker-apply-{listingID}")
	public ResponseEntity<String> apply(@PathVariable Long listingID, @ModelAttribute Applications applications,@AuthenticationPrincipal JobSeekersPrincipal principal) {
        
        Listings listings = listingsService.findListingsByID(listingID);
        
        String username = principal.getUsername();
        JobSeekers jobSeekers = jobSeekersService.getExistingUserInfo(username);
        
        Long jobSeekerID = (long)jobSeekers.getJobSeekerID();
		List<Applications> applicationsList = applicationsService.findApplicationsByJobSeekerId(jobSeekerID);
		
		for(Applications app : applicationsList)
		{
			if (app.getListingID().equals(listings))
			{
				return ResponseEntity.ok().body("{\"success\": true, \"message\": \"Listing has already been applied for.\"}");
			}
		}
               
        applications.setListingID(listings);
        applications.setJobSeekerID(jobSeekers);
        applications.setApplicationStatus("Pending");
        applications.setDateSent(LocalDate.now());

        applicationsService.submitApplications(applications);
       
        return ResponseEntity.ok().body("{\"success\": true, \"message\": \"Application submitted successfully.\"}");
 
	}
	
	@PostMapping("/delete-application/{applicationID}")
	public ResponseEntity<String> deleteApplication(@PathVariable Long applicationID) {
        
        Applications applications = applicationsService.findApplicationsByID(applicationID);      

        applicationsService.deleteApplications(applications);
        
        return ResponseEntity.ok().body("{\"success\": true, \"message\": \"Application deleted successfully.\"}");
 
	}
	
	@PostMapping("/reject-application/{applicationID}")
	public ResponseEntity<String> rejectApplication(@PathVariable Long applicationID) {
        
        Applications applications = applicationsService.findApplicationsByID(applicationID);      

        applicationsService.rejectApplications(applications);
        
        return ResponseEntity.ok().body("{\"success\": true, \"message\": \"Application rejected successfully.\"}");
 
	}
	
	@PostMapping("/accept-application/{applicationID}")
	public ResponseEntity<String> acceptApplication(@PathVariable Long applicationID) {
        
        Applications applications = applicationsService.findApplicationsByID(applicationID);      
        
        applicationsService.acceptApplications(applications);
        
        return ResponseEntity.ok().body("{\"success\": true, \"message\": \"Application accepted successfully.\"}");
 
	}
}
}