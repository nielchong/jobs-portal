package com.fdm.JobsPortal.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class JobSpecifics {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	@Column(name = "job_specifics_id")
	private int jobSpecificsID;
	@Column(name = "years_experience")
	private Integer yearsExperience;
	@Column(name = "career_field")
	private String careerField;
	@Column(name = "working_hours")
	private Integer workingHours;
	@Column(name = "requirements")
	private String requirements;
	@Column(name = "job_title")
	private String jobTitle;
	@Column(name = "salary")
	private Integer salary;
	
	@OneToOne(mappedBy = "jobSpecificsID")
	private Listings listings;
	
	public JobSpecifics() {
		super();
	}
				
	public JobSpecifics(Integer yearsExperience, String careerField, Integer workingHours,
			String requirements, String jobTitle, Integer salary) {
		super();
		this.yearsExperience = yearsExperience;
		this.careerField = careerField;
		this.workingHours = workingHours;
		this.requirements = requirements;
		this.jobTitle = jobTitle;
		this.salary = salary;
	}

	public int getJobSpecificsID() {
		return jobSpecificsID;
	}

	public void setJobSpecificsID(int jobSpecificsID) {
		this.jobSpecificsID = jobSpecificsID;
	}

	public Integer getYearsExperience() {
		return yearsExperience;
	}

	public void setYearsExperience(int yearsExperience) {
		this.yearsExperience = yearsExperience;
	}

	public String getCareerField() {
		return careerField;
	}

	public void setCareerField(String careerField) {
		this.careerField = careerField;
	}

	public Integer getWorkingHours() {
		return workingHours;
	}

	public void setWorkingHours(int workingHours) {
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

	public Integer getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public Listings getListings() {
		return listings;
	}

	public void setListings(Listings listings) {
		this.listings = listings;
	}
	
}
