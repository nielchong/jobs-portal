package com.fdm.JobsPortal.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.fdm.JobsPortal.entities.Listings;
import com.fdm.JobsPortal.services.ListingsService;

@Controller
public class ListingsController {

	@Autowired
	private ListingsService listingsService;
	
	@GetMapping("/listings")
	public String viewListings(Model model) {

		List<Listings> listings = listingsService.getAllListings();
		int listNumber = 1;
		
		model.addAttribute("listings", listings);
		model.addAttribute("listNumber",listNumber);
		return "listings";
		
	}
	
	@GetMapping("/post-listings")
	public String goToPostListingsPage(Model model) {

		model.addAttribute("listings", new Listings());
		
		return "post_listings";
	}

	@PostMapping("/post-listings")
	public String postNewListings(Listings listings) {

		listingsService.postListings(listings);
		
		return "redirect:/job-seeker-home";
		
	}
	
}
