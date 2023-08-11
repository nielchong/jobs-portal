package com.fdm.JobsPortal.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Listings {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "listing_id")
	private int listingID;
	
	@OneToMany(mappedBy = "listingID")
	private List<Applications> applications;
	
	@ManyToOne
	@JoinColumn(name = "FK_company_id")
	private Companies companyID;
	
	@OneToOne
	@JoinColumn(name = "FK_job_specifics_id")
	private JobSpecifics jobSpecificsID;
	
	@Column(name = "date_opened")
	private String dateOpened;
	@Column(name = "date_closed")
	private String dateClosed;
	
	public Listings() {
		super();
	}
	
	public Listings(Companies companyID, JobSpecifics jobSpecificsID, String dateOpened,
			String dateClosed) {
		super();
		this.companyID = companyID;
		this.jobSpecificsID = jobSpecificsID;
		this.dateOpened = dateOpened;
		this.dateClosed = dateClosed;
	}

	public int getListingID() {
		return listingID;
	}

	public void setListingID(int listingID) {
		this.listingID = listingID;
	}

	public Companies getCompanyID() {
		return companyID;
	}

	public void setCompanyID(Companies companyID) {
		this.companyID = companyID;
	}

	public JobSpecifics getJobSpecificsID() {
		return jobSpecificsID;
	}

	public void setJobSpecificsID(JobSpecifics jobSpecificsID) {
		this.jobSpecificsID = jobSpecificsID;
	}

	public String getDateOpened() {
		return dateOpened;
	}

	public void setDateOpened(String dateOpened) {
		this.dateOpened = dateOpened;
	}

	public String getDateClosed() {
		return dateClosed;
	}

	public void setDateClosed(String dateClosed) {
		this.dateClosed = dateClosed;
	}

	public List<Applications> getApplications() {
		return applications;
	}

	public void setApplications(List<Applications> applications) {
		this.applications = applications;
	}
	
}
