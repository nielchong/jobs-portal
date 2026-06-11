package com.JobsPortal.repositories;

import com.JobsPortal.entities.Companies;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompaniesRepo extends JpaRepository<Companies, Long> {

	Optional<Companies> findByUsername(String username);

	
}