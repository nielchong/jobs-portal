package com.fdm.JobsPortal.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Applications {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "application_id")
	private int applicationID;
	
	@ManyToOne
	@JoinColumn(name = "FK_job_seeker_id")
	private JobSeekers jobSeekerID;
	
	@ManyToOne
	@JoinColumn(name = "FK_listing_id")
	private Listings listingID;
	
	@Column(name = "application_status")
	private String applicationStatus;
	@Column(name = "date_sent")
	private LocalDateTime dateSent;
	
	public Applications() {
		super();
	}

	public Applications(JobSeekers jobSeekerID, Listings listingID, String applicationStatus,
			LocalDateTime dateSent) {
		super();
		this.jobSeekerID = jobSeekerID;
		this.listingID = listingID;
		this.applicationStatus = applicationStatus;
		this.dateSent = dateSent;
	}

	public int getApplicationID() {
		return applicationID;
	}

	public void setApplicationID(int applicationID) {
		this.applicationID = applicationID;
	}

	public JobSeekers getJobSeekerID() {
		return jobSeekerID;
	}

	public void setJobSeekerID(JobSeekers jobSeekerID) {
		this.jobSeekerID = jobSeekerID;
	}

	public Listings getListingID() {
		return listingID;
	}

	public void setListingID(Listings listings) {
		this.listingID = listings;
	}

	public String getApplicationStatus() {
		return applicationStatus;
	}

	public void setApplicationStatus(String applicationStatus) {
		this.applicationStatus = applicationStatus;
	}

	public LocalDateTime getDateSent() {
		return dateSent;
	}

	public void setDateSent(LocalDateTime dateSent) {
		this.dateSent = dateSent;
	}	
}
