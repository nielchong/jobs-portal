package com.fdm.JobsPortal.repositories;

import com.fdm.JobsPortal.entities.Applications;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationsRepo extends JpaRepository<Applications, Long> {
	
    @Query("SELECT a FROM Applications a WHERE a.jobSeekerID.id = :jobSeekerId")
    List<Applications> findByJobSeekerId(@Param("jobSeekerId") Long jobSeekerId);

    @Query("SELECT a FROM Applications a WHERE a.listingID.companyID.id = :companyID AND a.applicationStatus = 'Pending'")
	List<Applications> findCompanyPendingApplications(@Param("companyID") Long companyID);

    @Query("SELECT a FROM Applications a WHERE a.listingID.id = :listingId")
	List<Applications> findByListingId(@Param("listingId") Long listingId);
	
}