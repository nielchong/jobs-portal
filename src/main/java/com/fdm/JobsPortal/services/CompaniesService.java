package com.fdm.JobsPortal.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.fdm.JobsPortal.entities.Companies;
import com.fdm.JobsPortal.repositories.CompaniesRepo;

@Service
public class CompaniesService {

	@Autowired
	private CompaniesRepo companiesRepo;
	@Autowired
	private BCryptPasswordEncoder encoder;
	
	public boolean registerCompanies(Companies companies) {

		Optional<Companies> companiesOptional = companiesRepo.findByUsername(companies.getUsername());

		if (companiesOptional.isPresent()) {
			return false;
		} else {
			companies.setPassword(encoder.encode(companies.getPassword()));
			companiesRepo.save(companies);
			return true;
		}
	}
	
	public Companies findUserById(long userId) {
		
		Optional<Companies> companiesOptional = companiesRepo.findById(userId);
		
		return companiesOptional.orElse(new Companies());
	}

	public Companies getExistingUserInfo(String username) {
		return companiesRepo.findByUsername(username).get();
	}

	public List<Companies> getAllCompanies() {
		return companiesRepo.findAll();
	}
}
