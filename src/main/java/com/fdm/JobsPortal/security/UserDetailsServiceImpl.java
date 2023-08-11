package com.fdm.JobsPortal.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.fdm.JobsPortal.entities.Companies;
import com.fdm.JobsPortal.entities.JobSeekers;
import com.fdm.JobsPortal.repositories.CompaniesRepo;
import com.fdm.JobsPortal.repositories.JobSeekersRepo;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private JobSeekersRepo jobSeekersRepo;
	
	@Autowired
	private CompaniesRepo companiesRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Optional<JobSeekers> jobSeekersOptional = jobSeekersRepo.findByUsername(username);
		
		Optional<Companies> companiesOptional = companiesRepo.findByUsername(username);

		if(jobSeekersOptional.isPresent())
		{
			JobSeekers jobSeekers = jobSeekersOptional.get();
			return new JobSeekersPrincipal(jobSeekers);
		}
		
		else if(companiesOptional.isPresent())
		{
			Companies companies = companiesOptional.get();
			return new CompaniesPrincipal(companies);
		}
		
		throw new UsernameNotFoundException("Username not found.");
	}

}
