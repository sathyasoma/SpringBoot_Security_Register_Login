package com.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.demo.service.CustomerService;

@Configuration //this class willa cts a configuration
@EnableWebSecurity //to enable security configuration
public class AppSecurityConfig {

	
	//wiring the service layer object
	@Autowired
	private CustomerService service;
	
	//password encrypty
	@Bean
	public BCryptPasswordEncoder pwdEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	//to load the details of customer form service and encrytped data
	@Bean
	public DaoAuthenticationProvider authProvider()
	{
		DaoAuthenticationProvider authProvider= new  
				DaoAuthenticationProvider(service);
		authProvider.setPasswordEncoder(pwdEncoder());
		return authProvider;
	}
	
	//create autheneticationamanager
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config)
	{
		return config.getAuthenticationManager();
	}
	
	
	//filtering the requests
	@Bean
	public SecurityFilterChain securty(HttpSecurity http)
	{
		http.authorizeHttpRequests((req)->{
			
			req.requestMatchers("/register","/login")
			    .permitAll()
			    .anyRequest()
			    .authenticated();
		});
		return http.csrf(csrf->csrf.disable()).build();
	}
}
