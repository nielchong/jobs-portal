package com.fdm.JobsPortal.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdm.JobsPortal.entities.Companies;
import com.fdm.JobsPortal.entities.Listings;
import com.fdm.JobsPortal.repositories.ListingsRepo;

@Service
public class ListingsService {

	@Autowired
	private ListingsRepo listingsRepo;
	
	@Autowired
	private ApplicationsService applicationsService;
	
	public void postListings(Listings listings, Companies companies) {

		listings.setCompanyID(companies);
		listings.setDateOpened(LocalDate.now());
		listingsRepo.save(listings);
		
	}

	public List<Listings> getAllListings() {
		
		return listingsRepo.findAll();
	}
	
	public Listings findListingsByID(Long listingID)
	{
		Optional<Listings> listingsOptional = listingsRepo.findById(listingID);
		return listingsOptional.orElse(null);
	}

	public List<Listings> getCompanyListings(Long companyID) {
				
		return listingsRepo.findByCompanyId(companyID);
	}

	public void deleteListings(Listings listings) {
		
		long listingID = listings.getListingID();
		
		applicationsService.deleteApplicationsByListingId(listingID);
		
		listingsRepo.delete(listings);
		
	}
	
	public boolean updateListings(Listings listings,Listings updatedListings) {
		
		if (updatedListings.getDateClosed() != "")
			listings.setDateClosed(updatedListings.getDateClosed());
		if (updatedListings.getYearsExperience() != "")
			listings.setYearsExperience(updatedListings.getYearsExperience());
		if (updatedListings.getCareerField() != "")
			listings.setCareerField(updatedListings.getCareerField());
		if (updatedListings.getWorkingHours() != "")
			listings.setWorkingHours(updatedListings.getWorkingHours());
		if (updatedListings.getRequirements() != "")
			listings.setRequirements(updatedListings.getRequirements());
		if (updatedListings.getJobTitle() != "")
			listings.setJobTitle(updatedListings.getJobTitle());
		if (updatedListings.getSalary() != "")
			listings.setSalary(updatedListings.getSalary());
		
		listingsRepo.save(listings);
		return true;
	}

}