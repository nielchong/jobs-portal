package com.JobsPortal.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(12);
	}
	
	@Autowired(required = false)
	@Qualifier("userDetailsService")
	private UserDetailsService userDetailsService;

	@Autowired(required = false)
	@Qualifier("companyDetailsService")
	private UserDetailsService companyDetailsService;
	
	@Bean
	public AuthenticationProvider companyAuthProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(companyDetailsService);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}
	
	@Bean
	public AuthenticationProvider authProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}
	
	@Bean
	@Order(1)
	public SecurityFilterChain userFilterChain(HttpSecurity http) throws Exception {
		return http.securityMatcher("/job-seeker-**").csrf(AbstractHttpConfigurer::disable).authenticationProvider(authProvider())
				.formLogin(form -> form.loginPage("/job-seeker-login").permitAll().defaultSuccessUrl("/job-seeker-home"))
				.authorizeHttpRequests(
						authorize -> authorize
								.requestMatchers(
										new AntPathRequestMatcher("/job-seeker-home"),
										new AntPathRequestMatcher("/job-seeker-profile"),
										new AntPathRequestMatcher("/job-seeker-update"),
										new AntPathRequestMatcher("/job-seeker-listings"),
										new AntPathRequestMatcher("/job-seeker-applications"),
										new AntPathRequestMatcher("/job-seeker-view-company-list"),
										new AntPathRequestMatcher("/job-seeker-apply/{listingID}"))
								.hasRole("USER")
								.requestMatchers(
										new AntPathRequestMatcher("/"),
										new AntPathRequestMatcher("/job-seeker-login"),
										new AntPathRequestMatcher("/register-job-seeker"),
										new AntPathRequestMatcher("/register-company"),
										new AntPathRequestMatcher("/company-login"),
										new AntPathRequestMatcher("/logout"),
										new AntPathRequestMatcher("/h2/**"),
										new AntPathRequestMatcher("/css/**"),
										new AntPathRequestMatcher("/js/**"),
										new AntPathRequestMatcher("/images/**"))
								.permitAll().anyRequest().authenticated())			
								.logout(logout -> logout
										.logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
										.logoutSuccessUrl("/") 
										.invalidateHttpSession(true)).build();
	}
		
	@Bean
	@Order(2)
	public SecurityFilterChain companyFilterChain(HttpSecurity http) throws Exception {
		return http.securityMatcher("/company-**").csrf(AbstractHttpConfigurer::disable).authenticationProvider(companyAuthProvider())
				.formLogin(form -> form.loginPage("/company-login").permitAll().defaultSuccessUrl("/company-home"))
				.authorizeHttpRequests(
						authorize -> authorize
								.requestMatchers(
										new AntPathRequestMatcher("/company-home"),
										new AntPathRequestMatcher("/company-profile"),
										new AntPathRequestMatcher("/company-update"),
										new AntPathRequestMatcher("/company-listings"),
										new AntPathRequestMatcher("/company-listings-update"),
										new AntPathRequestMatcher("/company-applications"),
										new AntPathRequestMatcher("/company-all-listings"),
										new AntPathRequestMatcher("/company-view-job-seeker-list"),
										new AntPathRequestMatcher("/company-post-listings"))
								.hasRole("COMPANY")
								.requestMatchers(									
										new AntPathRequestMatcher("/"),
										new AntPathRequestMatcher("/job-seeker-login"),
										new AntPathRequestMatcher("/register-job-seeker"),
										new AntPathRequestMatcher("/company-login"),
										new AntPathRequestMatcher("/register-company"),
										new AntPathRequestMatcher("/logout"),
										new AntPathRequestMatcher("/h2/**"),
										new AntPathRequestMatcher("/css/**"),
										new AntPathRequestMatcher("/js/**"),
										new AntPathRequestMatcher("/images/**"))
								.permitAll()
								.anyRequest().authenticated())
								.logout(logout -> logout
										.logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
										.logoutSuccessUrl("/") 
										.invalidateHttpSession(true)).build();
	}

}
