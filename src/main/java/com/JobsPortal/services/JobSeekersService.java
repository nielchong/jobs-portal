package com.JobsPortal.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.JobsPortal.entities.JobSeekers;
import com.JobsPortal.repositories.JobSeekersRepo;

@Service
public class JobSeekersService {

	@Autowired(required = false)
	private JobSeekersRepo jobSeekersRepo;
	@Autowired(required = false)
	private BCryptPasswordEncoder encoder;
	
	public boolean registerJobSeekers(JobSeekers jobSeekers) {

		Optional<JobSeekers> jobSeekersOptional = jobSeekersRepo.findByUsername(jobSeekers.getUsername());

		if (jobSeekersOptional.isPresent()) {
			return false;
		} else {
			jobSeekers.setPassword(encoder.encode(jobSeekers.getPassword()));
			jobSeekersRepo.save(jobSeekers);
			return true;
		}
	}
	
	public void updateJobSeekers(JobSeekers jobSeekers, JobSeekers updatedJobSeekers) {

		
			if (updatedJobSeekers.getAddress() != "")
				jobSeekers.setAddress(updatedJobSeekers.getAddress());
			if (updatedJobSeekers.getPassword() != "") 
			{
				jobSeekers.setPassword(updatedJobSeekers.getPassword());
				jobSeekers.setPassword(encoder.encode(jobSeekers.getPassword()));
			}
			if (updatedJobSeekers.getFirstName() != "")
				jobSeekers.setFirstName(updatedJobSeekers.getFirstName());
			if (updatedJobSeekers.getLastName() != "")
				jobSeekers.setLastName(updatedJobSeekers.getLastName());
			if (updatedJobSeekers.getContactNumber() != "")
				jobSeekers.setContactNumber(updatedJobSeekers.getContactNumber());
			if (updatedJobSeekers.getResume() != "")
				jobSeekers.setResume(updatedJobSeekers.getResume());
			
			jobSeekersRepo.save(jobSeekers);
					
	}
	
	public JobSeekers findUserById(long userId) {
		
		Optional<JobSeekers> jobSeekersOptional = jobSeekersRepo.findById(userId);
		
		return jobSeekersOptional.orElse(new JobSeekers());
	}

	public JobSeekers getExistingUserInfo(String username) {
		return jobSeekersRepo.findByUsername(username).get();
	}

	public List<JobSeekers> getAllJobSeekers() {
		return jobSeekersRepo.findAll();
	}

}
