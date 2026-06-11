package com.JobsPortal.controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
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
import org.thymeleaf.util.StringUtils;

import com.JobsPortal.entities.Companies;
import com.JobsPortal.entities.Listings;
import com.JobsPortal.security.CompaniesPrincipal;
import com.JobsPortal.services.CompaniesService;
import com.JobsPortal.services.ListingsService;

@Controller
public class ListingsController {

	@Autowired(required = false)
	private ListingsService listingsService;
	
	@Autowired(required = false)
	private CompaniesService companiesService;
	
	private boolean onlyLetters(String s) {
	    String letters = "^[a-zA-Z ,]+$";
	    return s.matches(letters);
	}
	
	private boolean onlyNumbers(String s) {
	    String numbers = "[0-9 ]+";
	    return s.matches(numbers);
	}
	
	private boolean onlyTimePeriod(String s) {
	    String timePeriod = "^(0?[1-9]|1[0-2])\\.(0[0-9]|[1-5][0-9])[ap]m - (0?[1-9]|1[0-2])\\.(0[0-9]|[1-5][0-9])[ap]m$";
	    return s.matches(timePeriod);
	}
	
	private boolean onlyDate(String s) {
	    String date = "^(?:\\d{4}-(?:0[1-9]|1[0-2])-(?:0[1-9]|[12]\\d|3[01]))$";
	    return s.matches(date);
	}
	
	private boolean onlyDollars(String s) {
	    String dollars = "\\$\\d+(\\.\\d{1,2})?";
	    return s.matches(dollars);
	}
	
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
	
	@GetMapping("/company-all-listings")
	public String listings(Model model) {

		List<Listings> listings = listingsService.getAllListings();
		
		model.addAttribute("listings", listings);
		return "listings";
		
	}
	
	@GetMapping("/company-post-listings")
	public String goToPostListingsPage(Model model) {

		model.addAttribute("listings", new Listings());
		
		return "post_listings";
	}

	@PostMapping("/company-post-listings")
	public String postNewListings(Model model, Listings listings,@AuthenticationPrincipal CompaniesPrincipal principal) {

		List<String> errorMessages = new ArrayList<>();
		
	    if (StringUtils.isEmpty(listings.getDateClosed()))
	    {
	        errorMessages.add("Closing date field cannot be empty.");
	    }
	    
	    if (!onlyDate(listings.getDateClosed()) && !listings.getDateClosed().isEmpty())
	    {
	    	errorMessages.add("Closing date field must be in the form of YYYY-MM-DD and be a valid date.");
	    }
	    
	    
	    if (StringUtils.isEmpty(listings.getJobTitle()))
	    {
	        errorMessages.add("Job title field cannot be empty.");
	    }
	    
	    if (!onlyLetters(listings.getJobTitle()) && !listings.getJobTitle().isEmpty())
	    {
	    	errorMessages.add("Job title can contain only letters. Please use only letters.");
	    }
	    
	    
	    if (StringUtils.isEmpty(listings.getWorkingHours()))
	    {
	        errorMessages.add("Working hours field cannot be empty.");
	    }
	    
	    if (!onlyTimePeriod(listings.getWorkingHours()) && !listings.getWorkingHours().isEmpty())
	    {
	    	errorMessages.add("Working hours must be in the form of a valid time period. For example: 9.15am - 5.30pm");
	    }
	    
	    
	    if (!onlyLetters(listings.getCareerField()) && !listings.getCareerField().isEmpty())
	    {
	    	errorMessages.add("Career field can contain only letters. Please use only letters.");
	    }
	    
	    if (!onlyNumbers(listings.getYearsExperience()) && !listings.getYearsExperience().isEmpty())
	    {
	    	errorMessages.add("Years of experience required can contain only numbers. Please use only numbers.");
	    }
	    
	    if (!onlyDollars(listings.getSalary()) && !listings.getSalary().isEmpty())
	    {
	    	errorMessages.add("Salary must be in the form of a $ symbol, followed by a numeral. For example: $3250.25");
	    }
	    	    
	    if (!errorMessages.isEmpty())
	    {
	        model.addAttribute("errorMessages", errorMessages);
	        return "post_listings";
	    }
	    
	    if (!listings.getDateClosed().isEmpty())
	    {
	    	String dateString = listings.getDateClosed();
	    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	    	LocalDate dateClosed = LocalDate.parse(dateString, formatter);
	    
	    	if(dateClosed.isBefore(LocalDate.now()))
	    	{
	    		String errorMessage = "Date closed cannot be before today. Please use a date after today's date.";
	    		model.addAttribute("errorMessage",errorMessage);
	    		return "post_listings";
	    	}
	    }
	    
	    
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
	public String updateCompanyListings(@AuthenticationPrincipal CompaniesPrincipal principal, Model model,@ModelAttribute Listings updatedListings) {
	
		long listingID = updatedListings.getListingID();
		
		boolean isCompanyListing = false;
		
		String username = principal.getUsername();
		
		Companies companies = companiesService.getExistingUserInfo(username);
		
		List<Listings> companyListings = companies.getListings();
		
		 for (Listings listing : companyListings)
		 {
			long listingIDCompany = listing.getListingID();
		 	if (listingIDCompany == listingID)
		 	{
		 		isCompanyListing = true;
		 		continue;
		 	}
		 }
		 
		 if(isCompanyListing)
		 {
			 List<String> errorMessages = new ArrayList<>();
							    
			    if (!onlyDate(updatedListings.getDateClosed()) && !updatedListings.getDateClosed().isEmpty())
			    {
			    	errorMessages.add("Closing date field must be in the form of YYYY-MM-DD and be a valid date.");
			    }			    
			    
			    if (!onlyLetters(updatedListings.getJobTitle()) && !updatedListings.getJobTitle().isEmpty())
			    {
			    	errorMessages.add("Job title can contain only letters. Please use only letters.");
			    }
			    		    
			    if (!onlyTimePeriod(updatedListings.getWorkingHours()) && !updatedListings.getWorkingHours().isEmpty())
			    {
			    	errorMessages.add("Working hours must be in the form of a valid time period. For example: 9.15am - 5.30pm");
			    }
			    
			    
			    if (!onlyLetters(updatedListings.getCareerField()) && !updatedListings.getCareerField().isEmpty())
			    {
			    	errorMessages.add("Career field can contain only letters. Please use only letters.");
			    }
			    
			    if (!onlyNumbers(updatedListings.getYearsExperience()) && !updatedListings.getYearsExperience().isEmpty())
			    {
			    	errorMessages.add("Years of experience required can contain only numbers. Please use only numbers.");
			    }
			    
			    if (!onlyDollars(updatedListings.getSalary()) && !updatedListings.getSalary().isEmpty())
			    {
			    	errorMessages.add("Salary must be in the form of a $ symbol, followed by a numeral. For example: $3250.25");
			    }
			    
			    if (!errorMessages.isEmpty())
			    {
			        model.addAttribute("errorMessages", errorMessages);
			        return "company_listings_update";
			    }
			    
			    if (!updatedListings.getDateClosed().isEmpty())
			    {
			    	String dateString = updatedListings.getDateClosed();
			    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			    	LocalDate dateClosed = LocalDate.parse(dateString, formatter);
			    
			    	if(dateClosed.isBefore(LocalDate.now()))
			    	{
			    		String errorMessage = "Date closed cannot be before today. Please use a date after today's date.";
			    		model.addAttribute("errorMessage",errorMessage);
			    		return "company_listings_update";
			    	}
			    } 
		 	}
		 	
		 	else
		 	{
	 			String errorMessage = "You cannot update this listing as it does not belong to your company or the listing does not exist.";
	 			model.addAttribute("errorMessage", errorMessage);			
				return "company_listings_update";
		 	}
		 
			 Listings listings = listingsService.findListingsByID(listingID);
		
			 listingsService.updateListings(listings,updatedListings);
			
			 return "redirect:/company-listings";
		 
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