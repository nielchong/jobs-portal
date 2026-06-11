package com.JobsPortal.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.JobsPortal.entities.Applications;
import com.JobsPortal.repositories.ApplicationsRepo;

@Service
public class ApplicationsService {
	
	@Autowired(required = false)
	private ApplicationsRepo applicationsRepo;
	
	public List<Applications> getAllApplications() {
		
		return applicationsRepo.findAll();
	}
	
	public void submitApplications(Applications applications) {

		applicationsRepo.save(applications);
		
	}
	
    public List<Applications> findApplicationsByJobSeekerId(Long jobSeekerId) {
        return applicationsRepo.findByJobSeekerId(jobSeekerId);		
	}
    
    public void deleteApplicationsByListingId(Long listingId) {
    	List<Applications> applications =  applicationsRepo.findByListingId(listingId);	
    	for(Applications app : applications)
    	{
    		applicationsRepo.delete(app);
    	}
	}

	public Applications findApplicationsByID(Long applicationID) {
		Optional<Applications> applicationsOptional = applicationsRepo.findById(applicationID);
		return applicationsOptional.get();
	}

	public void deleteApplications(Applications applications) {

		applicationsRepo.delete(applications);
		
	}

	public List<Applications> findCompanyPendingApplications(Long companyID) {

		return applicationsRepo.findCompanyPendingApplications(companyID);
			
	}

	public void acceptApplications(Applications applications) {
		
		applications.setApplicationStatus("Accepted");
		applicationsRepo.save(applications);
		
	}

	public void rejectApplications(Applications applications) {
		
		applications.setApplicationStatus("Rejected");
		applicationsRepo.save(applications);
		
	}
    
	
}
