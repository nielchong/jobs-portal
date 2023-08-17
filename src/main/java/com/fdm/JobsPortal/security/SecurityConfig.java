package com.fdm.JobsPortal.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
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
	
//	@Autowired
//	@Qualifier("userDetailsService")
//	private UserDetailsService userDetailsService;
//
//	@Bean
//	public AuthenticationProvider authProvider() {
//		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//		provider.setUserDetailsService(userDetailsService);
//		provider.setPasswordEncoder(passwordEncoder());
//		return provider;
//	}
//	
//	@Bean
//	public SecurityFilterChain userFilterChain(HttpSecurity http) throws Exception {
//		return http.csrf(AbstractHttpConfigurer::disable).authenticationProvider(authProvider())
//				.formLogin(form -> form.loginPage("/job-seeker-login").permitAll().defaultSuccessUrl("/job-seeker-home"))
//				.authorizeHttpRequests(
//						authorize -> authorize
//								.requestMatchers(
//										new AntPathRequestMatcher("/job-seeker-home"))
//								.hasRole("USER")
//								.requestMatchers(
//										new AntPathRequestMatcher("/"),
//										new AntPathRequestMatcher("/job-seeker-login"),
//										new AntPathRequestMatcher("/register-job-seeker"),
//										new AntPathRequestMatcher("/company-login"),
//										new AntPathRequestMatcher("/register-company"),
//										new AntPathRequestMatcher("/h2/**"),
//										new AntPathRequestMatcher("/css/**"),
//										new AntPathRequestMatcher("/js/**"),
//										new AntPathRequestMatcher("/images/**"))
//								.permitAll().anyRequest().authenticated())			
//						.logout(Customizer.withDefaults()).build();
//	}
	
	@Autowired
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
	public SecurityFilterChain companyFilterChain(HttpSecurity http) throws Exception {
		return http.csrf(AbstractHttpConfigurer::disable).authenticationProvider(companyAuthProvider())
				.formLogin(form -> form.loginPage("/company-login").permitAll().defaultSuccessUrl("/company-home"))
				.authorizeHttpRequests(
						authorize -> authorize
								.requestMatchers(
										new AntPathRequestMatcher("/company-home"))
								.hasRole("COMPANY")
								.requestMatchers(									
										new AntPathRequestMatcher("/"),
										new AntPathRequestMatcher("/job-seeker-login"),
										new AntPathRequestMatcher("/register-job-seeker"),
										new AntPathRequestMatcher("/company-login"),
										new AntPathRequestMatcher("/register-company"),
										new AntPathRequestMatcher("/h2/**"),
										new AntPathRequestMatcher("/css/**"),
										new AntPathRequestMatcher("/js/**"),
										new AntPathRequestMatcher("/images/**"))
								.permitAll().anyRequest().authenticated())
				.logout(Customizer.withDefaults()).build();
	}

}
