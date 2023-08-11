package com.fdm.JobsPortal.security;

import org.springframework.beans.factory.annotation.Autowired;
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

	@Autowired
	private UserDetailsService userDetailsService;

	@Bean
	public AuthenticationProvider authProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(12);
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http.csrf(AbstractHttpConfigurer::disable)
				.formLogin(form -> form.loginPage("/login").permitAll().defaultSuccessUrl("/home"))
				.authorizeHttpRequests(
						authorize -> authorize
								.requestMatchers(new AntPathRequestMatcher("/"), new AntPathRequestMatcher("/login"),
										new AntPathRequestMatcher("/register-job-seeker"),new AntPathRequestMatcher("/register-company"),
										new AntPathRequestMatcher("/h2/**"),
										new AntPathRequestMatcher("/css/**"), new AntPathRequestMatcher("/js/**"),
										new AntPathRequestMatcher("/images/**"))
								.permitAll().anyRequest().authenticated())
				.logout(Customizer.withDefaults()).build();
	}

}
