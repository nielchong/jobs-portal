package com.fdm.JobsPortal.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdm.JobsPortal.entities.Listings;
import com.fdm.JobsPortal.repositories.ListingsRepo;

@Service
public class ListingsService {

	@Autowired
	private ListingsRepo listingsRepo;
	
	public void postListings(Listings listings) {

		listingsRepo.save(listings);
		
	}

	public List<Listings> getAllListings() {
		
		return listingsRepo.findAll();
	}
	
	public Listings findListingsByID(Long listingID)
	{
		return listingsRepo.findListingsByID(listingID);
	}

}