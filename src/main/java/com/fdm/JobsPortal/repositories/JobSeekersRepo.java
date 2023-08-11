package com.fdm.JobsPortal.repositories;

import com.fdm.JobsPortal.entities.JobSeekers;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobSeekersRepo extends JpaRepository<JobSeekers, Long> {

	Optional<JobSeekers> findByUsername(String username);

}