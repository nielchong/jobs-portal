package com.fdm.JobsPortal.repositories;

import com.fdm.JobsPortal.entities.Applications;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationsRepo extends JpaRepository<Applications, Long> {

}