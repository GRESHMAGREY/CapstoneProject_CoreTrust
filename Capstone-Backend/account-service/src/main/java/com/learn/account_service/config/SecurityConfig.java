package com.learn.account_service.config;
 
import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
 
import com.learn.account_service.security.JwtAuthFilter;
 
@Configuration

@EnableWebSecurity

public class SecurityConfig {
 
    private final JwtAuthFilter jwtAuthFilter;
 
    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {

        this.jwtAuthFilter = jwtAuthFilter;

    }
 
    @Bean

    public BCryptPasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }
 
    @Bean

    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
 
        http

            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
            		
            	    .requestMatchers("/auth/**").permitAll()
            	    .requestMatchers("/admin/accounts/stats").permitAll()


            	    // internal
            	    .requestMatchers("/accounts/internal/**").permitAll()

            	    // branches → ADMIN + CUSTOMER
            	    .requestMatchers("/branches/**")
            	        .hasAnyRole("ADMIN", "CUSTOMER")

            	    // customer endpoints
            	    .requestMatchers(
            	        "/accounts/open",
            	        "/accounts/*"
            	    ).hasRole("CUSTOMER")

            	    // admin endpoints
            	    .requestMatchers("/admin/**").hasRole("ADMIN")

            	    .anyRequest().authenticated()
            	)


            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
 
        return http.build();

    }

}
 
 

 