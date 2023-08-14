package com.fdm.JobsPortal.repositories;

import com.fdm.JobsPortal.entities.Listings;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ListingsRepo extends JpaRepository<Listings, Long> {
	
	@Query("SELECT l FROM Listings l JOIN FETCH l.listingID WHERE l.id = :id")
    Listings findListingsByID(@Param("id") Long id);
	
}