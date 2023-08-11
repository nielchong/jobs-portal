package com.fdm.JobsPortal.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.fdm.JobsPortal.entities.JobSeekers;
import com.fdm.JobsPortal.repositories.JobSeekersRepo;

@Service
public class JobSeekersService {

	@Autowired
	private JobSeekersRepo jobSeekersRepo;
	@Autowired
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
	
	public JobSeekers findUserById(long userId) {
		
		Optional<JobSeekers> jobSeekersOptional = jobSeekersRepo.findById(userId);
		
		return jobSeekersOptional.orElse(new JobSeekers());
	}

	public JobSeekers getExistingUserInfo(String username) {
		return jobSeekersRepo.findByUsername(username).get();
	}

	public List<JobSeekers> getAllUsers() {
		return jobSeekersRepo.findAll();
	}
}
