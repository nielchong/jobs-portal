package com.fdm.JobsPortal.controllers;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.fdm.JobsPortal.entities.Applications;
import com.fdm.JobsPortal.entities.Listings;
import com.fdm.JobsPortal.services.ApplicationsService;
import com.fdm.JobsPortal.services.ListingsService;

@Controller
public class ApplicationsController {

	@Autowired
	private ApplicationsService applicationsService;
	
	@Autowired
	private ListingsService listingsService;
	
	@GetMapping("/applications")
	public String viewListings(Model model) {

		List<Applications> applications = applicationsService.getAllApplications();
		int listNumber = 1;
		
		model.addAttribute("applications", applications);
		model.addAttribute("listNumber",listNumber);
		return "applications";
		
	}
	
	@PostMapping("/applications")
	public ResponseEntity<String> apply(@PathVariable Long listingId) {
        Applications applications = new Applications();
        Listings listings = listingsService.findListingsByID(listingId);
        
        applications.setListingID(listings);
        applications.setApplicationStatus("Pending");
        applications.setDateSent(LocalDateTime.now());

        applicationsService.submitApplications(applications);

        return ResponseEntity.ok("Application submitted successfully.");
    }
}