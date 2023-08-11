package com.fdm.JobsPortal.repositories;

import com.fdm.JobsPortal.entities.Listings;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ListingsRepo extends JpaRepository<Listings, Long> {

}