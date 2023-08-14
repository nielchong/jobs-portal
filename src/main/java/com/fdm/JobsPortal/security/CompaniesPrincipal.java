package com.fdm.JobsPortal.security;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.fdm.JobsPortal.entities.Companies;

public class CompaniesPrincipal implements UserDetails {

	private Companies companies;

	public CompaniesPrincipal(Companies companies) {
		super();
		this.companies = companies;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.singleton(new SimpleGrantedAuthority("ROLE_COMPANY"));
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return companies.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return companies.getUsername();
	}

	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return true;
	}

}
