package com.fdm.JobsPortal.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdm.JobsPortal.entities.Applications;
import com.fdm.JobsPortal.repositories.ApplicationsRepo;

@Service
public class ApplicationsService {
	
	@Autowired
	private ApplicationsRepo applicationsRepo;
	
	public List<Applications> getAllApplications() {
		
		return applicationsRepo.findAll();
	}
	
	public void submitApplications(Applications applications) {

		applicationsRepo.save(applications);
		
	}
	
}
