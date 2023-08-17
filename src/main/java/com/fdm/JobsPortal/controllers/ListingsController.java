package com.fdm.JobsPortal.controllers;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fdm.JobsPortal.entities.Companies;
import com.fdm.JobsPortal.entities.Listings;
import com.fdm.JobsPortal.security.CompaniesPrincipal;
import com.fdm.JobsPortal.services.CompaniesService;
import com.fdm.JobsPortal.services.ListingsService;

@Controller
public class ListingsController {

	@Autowired
	private ListingsService listingsService;
	
	@Autowired
	private CompaniesService companiesService;
	
	@GetMapping("/job-seeker-listings")
	public String jobSeekerListings(Model model) {

		List<Listings> listings = listingsService.getAllListings();
		
		model.addAttribute("listings", listings);
		return "job_seeker_listings";	
	}
	
	@GetMapping("/company-listings")
	public String companyListings(Model model,@AuthenticationPrincipal CompaniesPrincipal principal) {

        String username = principal.getUsername();
        Companies companies = companiesService.getExistingUserInfo(username);
		Long companyID = (long)companies.getCompaniesID();
		
		List<Listings> listings = listingsService.getCompanyListings(companyID);
		
		model.addAttribute("listings", listings);
		return "company_listings";
		
	}
	
	@GetMapping("/listings")
	public String listings(Model model) {

		List<Listings> listings = listingsService.getAllListings();
		
		model.addAttribute("listings", listings);
		return "listings";
		
	}
	
	@GetMapping("/post-listings")
	public String goToPostListingsPage(Model model) {

		model.addAttribute("listings", new Listings());
		
		return "post_listings";
	}

	@PostMapping("/post-listings")
	public String postNewListings(Listings listings,@AuthenticationPrincipal CompaniesPrincipal principal) {

		String username = principal.getUsername();
        Companies companies = companiesService.getExistingUserInfo(username);
		
		listingsService.postListings(listings,companies);
		
		return "redirect:/company-home";
		
	}
	
	@GetMapping("/company-listings-update")
	public String goToUpdateCompanyListingsPage(Model model,Listings listings) {
		
		model.addAttribute("listings", listings);
		
		return "company_listings_update";		
	}
	
	@PostMapping("/company-listings-update")
	public String updateCompany(Model model,@ModelAttribute Listings updatedListings,@RequestParam(required=false) boolean listingNotExists) {
	
		long listingID = updatedListings.getListingID();
		
		 if (listingsService.findListingsByID(listingID) == null)
		 {
			listingNotExists = true;
			model.addAttribute("listingNotExists", listingNotExists);			
			return "company_listings_update";
		 }
		 else
		 {
			 Listings listings = listingsService.findListingsByID(listingID);
		
			 listingsService.updateListings(listings,updatedListings);
			
			 return "redirect:/company-listings";
		 }
	}
	
	@RestController
	public class RestListingsController {		
	
	@PostMapping("/delete-listing/{listingsID}")
	public ResponseEntity<String> delete(@PathVariable Long listingsID) {
        
        Listings listings = listingsService.findListingsByID(listingsID);      

        listingsService.deleteListings(listings);
        
        return ResponseEntity.ok().body("{\"success\": true, \"message\": \"Listing deleted successfully.\"}");
 
		}
	}
}