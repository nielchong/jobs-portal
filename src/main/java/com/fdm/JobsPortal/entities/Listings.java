package com.fdm.JobsPortal.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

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
		
	@Column(name = "date_opened")
	private LocalDate dateOpened;
	@Column(name = "date_closed")
	private String dateClosed;
	@Column(name = "years_experience")
	private String yearsExperience;
	@Column(name = "career_field")
	private String careerField;
	@Column(name = "working_hours")
	private String workingHours;
	@Column(name = "requirements")
	private String requirements;
	@Column(name = "job_title")
	private String jobTitle;
	@Column(name = "salary")
	private String salary;
	
	public Listings() {
		super();
	}	
	
	public Listings(Companies companyID, LocalDate dateOpened, String dateClosed,
			String yearsExperience, String careerField, String workingHours, String requirements, String jobTitle,
			String salary) {
		super();
		this.companyID = companyID;
		this.dateOpened = dateOpened;
		this.dateClosed = dateClosed;
		this.yearsExperience = yearsExperience;
		this.careerField = careerField;
		this.workingHours = workingHours;
		this.requirements = requirements;
		this.jobTitle = jobTitle;
		this.salary = salary;
	}



	public int getListingID() {
		return listingID;
	}

	public void setListingID(int listingID) {
		this.listingID = listingID;
	}

	public List<Applications> getApplications() {
		return applications;
	}

	public void setApplications(List<Applications> applications) {
		this.applications = applications;
	}

	public Companies getCompanyID() {
		return companyID;
	}

	public void setCompanyID(Companies companyID) {
		this.companyID = companyID;
	}

	public LocalDate getDateOpened() {
		return dateOpened;
	}

	public void setDateOpened(LocalDate dateOpened) {
		this.dateOpened = dateOpened;
	}

	public String getDateClosed() {
		return dateClosed;
	}

	public void setDateClosed(String dateClosed) {
		this.dateClosed = dateClosed;
	}

	public String getYearsExperience() {
		return yearsExperience;
	}

	public void setYearsExperience(String yearsExperience) {
		this.yearsExperience = yearsExperience;
	}

	public String getCareerField() {
		return careerField;
	}

	public void setCareerField(String careerField) {
		this.careerField = careerField;
	}

	public String getWorkingHours() {
		return workingHours;
	}

	public void setWorkingHours(String workingHours) {
		this.workingHours = workingHours;
	}

	public String getRequirements() {
		return requirements;
	}

	public void setRequirements(String requirements) {
		this.requirements = requirements;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	
	
}
