package com.fdm.JobsPortal.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.fdm.JobsPortal.entities.Companies;
import com.fdm.JobsPortal.repositories.CompaniesRepo;

@Service
@Qualifier("companyDetailsService")
public class CompanyDetailsService implements UserDetailsService {

  @Autowired
  private CompaniesRepo companiesRepo;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

    Optional<Companies> companiesOptional = companiesRepo.findByUsername(username);

    Companies companies = companiesOptional.orElseThrow(() -> new UsernameNotFoundException("User not found"));
    return new CompaniesPrincipal(companies);
  }

}