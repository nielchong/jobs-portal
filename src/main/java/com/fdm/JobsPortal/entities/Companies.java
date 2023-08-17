package com.fdm.JobsPortal.entities;

import java.util.List;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotEmpty;


@Entity
public class Companies {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "company_id")
	private int companiesID;
	private String name;
	private String address;
	@Column(name = "contact_number")
	private String contactNumber;
	private String profile;
	private String username;
	private String password;
	
	@OneToMany(mappedBy = "companyID")
	private List<Listings> listings;
	
	public Companies() {
		super();
	}
	
	public Companies(String name, String address, String contactNumber, String profile, String username,
			String password) {
		super();
		this.name = name;
		this.address = address;
		this.contactNumber = contactNumber;
		this.profile = profile;
		this.username = username;
		this.password = password;
	}

	public int getCompaniesID() {
		return companiesID;
	}

	public void setCompaniesID(int companyID) {
		this.companiesID = companyID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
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

	public List<Listings> getListings() {
		return listings;
	}

	public void setListings(List<Listings> listings) {
		this.listings = listings;
	}
	
}
