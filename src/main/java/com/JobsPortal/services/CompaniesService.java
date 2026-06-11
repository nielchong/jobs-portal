package com.JobsPortal.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.JobsPortal.entities.Companies;
import com.JobsPortal.repositories.CompaniesRepo;

@Service
public class CompaniesService {

	@Autowired(required = false)
	private CompaniesRepo companiesRepo;
	@Autowired(required = false)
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

	public void updateCompanies(Companies companies, Companies updatedCompanies) {

		if (updatedCompanies.getAddress() != "")
			companies.setAddress(updatedCompanies.getAddress());
		if (updatedCompanies.getPassword() != "") 
		{
			companies.setPassword(updatedCompanies.getPassword());
			companies.setPassword(encoder.encode(updatedCompanies.getPassword()));
		}
		if (updatedCompanies.getName() != "")
			companies.setName(updatedCompanies.getName());
		if (updatedCompanies.getContactNumber() != "")
			companies.setContactNumber(updatedCompanies.getContactNumber());
		if (updatedCompanies.getProfile() != "")
			companies.setProfile(updatedCompanies.getProfile());
		
		companiesRepo.save(companies);
		
	}
		
}
