package com.fdm.JobsPortal.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class JobSeekers {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "job_seeker_id")
	private int jobSeekerID;
	private String firstName;
	private String lastName;
	private String address;
	@Column(name = "contact_number")
	private String contactNumber;
	private String resume;
	private String username;
	private String password;
	
	@OneToMany(mappedBy = "jobSeekerID")
	private List<Applications> applications;
	
	

	public JobSeekers(String firstName, String lastName, String address, String contactNumber, String resume,
			String username, String password, List<Applications> applications) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.address = address;
		this.contactNumber = contactNumber;
		this.resume = resume;
		this.username = username;
		this.password = password;
		this.applications = applications;
	}


	public JobSeekers() {
		super();
	}


	public int getJobSeekerID() {
		return jobSeekerID;
	}



	public void setJobSeekerID(int jobSeekerID) {
		this.jobSeekerID = jobSeekerID;
	}



	public String getFirstName() {
		return firstName;
	}



	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}



	public String getLastName() {
		return lastName;
	}



	public void setLastName(String lastName) {
		this.lastName = lastName;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}



	public String getContactNumber() {
		return contactNumber;
	}



	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}



	public String getResume() {
		return resume;
	}



	public void setResume(String resume) {
		this.resume = resume;
	}



	public String getUsername() {
		return username;
	}



	public void setUsername(String username) {
		this.username = username;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public List<Applications> getApplications() {
		return applications;
	}



	public void setApplications(List<Applications> applications) {
		this.applications = applications;
	}

	
}
