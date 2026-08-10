package com.portal.jobportal.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.portal.jobportal.services.CustomUserDetailsService;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;


@Configuration
public class WebSecurityConfig {
	
	private final CustomUserDetailsService customUserDetailsService;
	
	private final CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;
	
	@Autowired
	public WebSecurityConfig(CustomUserDetailsService customUserDetailsService, CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler)
	{
		this.customUserDetailsService = customUserDetailsService;
		this.customAuthenticationSuccessHandler = customAuthenticationSuccessHandler;
	}
	
	private final String[] publicUrl = {
	        "/",
	        "/global-search/**",
	        "/register",
	        "/register/**",
	        "/login",
	        "/webjars/**",
	        "/resources/**",
	        "/assets/**",
	        "/static/**",
	        "/css/**",
	        "/js/**",
	        "/images/**",
	        "/uploads/**",
	        "/vendor/**",
	        "/summernote/**",
	        "/*.css",
	        "/*.js",
	        "/*.js.map",
	        "/fonts/**",
	        "/favicon.ico",
	        "/error"
	};

	
	@Bean
	protected SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		http.authenticationProvider(authenticationProvider());
		
		http.authorizeHttpRequests(auth -> {
			auth.requestMatchers(publicUrl).permitAll();
			auth.anyRequest().authenticated();
		});
		
		http.formLogin(form -> form.loginPage("/login").permitAll().successHandler(customAuthenticationSuccessHandler))
									.logout(logout -> {
										logout.logoutUrl("/logout");
										logout.logoutSuccessUrl("/");
									}).cors(Customizer.withDefaults())
									  .csrf(csrf -> csrf.disable());
		
		return http.build();
	}

	@Bean
	public AuthenticationProvider authenticationProvider() {
		
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(customUserDetailsService);
		authenticationProvider.setPasswordEncoder(passwordEncoder());
		
	
		return authenticationProvider;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
	}

}
