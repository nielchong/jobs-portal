package com.JobsPortal.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.JobsPortal.entities.JobSeekers;
import com.JobsPortal.repositories.JobSeekersRepo;

@Service
@Qualifier("userDetailsService")
public class JobSeekerDetailsServiceImpl implements UserDetailsService {

	@Autowired(required = false)
	private JobSeekersRepo jobSeekersRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Optional<JobSeekers> jobSeekersOptional = jobSeekersRepo.findByUsername(username);

		JobSeekers jobSeekers = jobSeekersOptional.orElseThrow(() -> new UsernameNotFoundException("User not found"));
		return new JobSeekersPrincipal(jobSeekers);
	}
}