package com.fdm.JobsPortal.repositories;

import com.fdm.JobsPortal.entities.JobSpecifics;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobSpecificsRepo extends JpaRepository<JobSpecifics, Long> {

}