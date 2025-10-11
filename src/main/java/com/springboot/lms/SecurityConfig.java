package com.springboot.lms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Note: We are commenting out the fields that are no longer referenced after temporarily disabling security
    // private static final Logger logger = LoggerFactory.getLogger(SecurityConfig.class);

    @Bean
    // Note: Temporarily removing JwtFilter from parameters as we are disabling authentication
    // SecurityFilterChain filterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf((csrf) -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize
                        // TEMPORARY FIX: PERMIT ALL REQUESTS FOR TESTING.
                        // This allows the frontend to call the backend without authentication,
                        // eliminating the authentication prompt and simplifying CORS debugging.
                        .anyRequest().permitAll()
                )
                // Note: We are commenting out the filter addition and httpBasic settings
                // because we have disabled authentication entirely above.
                // .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                // .httpBasic(Customizer.withDefaults());
        ;
        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager getAuthManager(AuthenticationConfiguration auth)
            throws Exception {
        return auth.getAuthenticationManager();
    }
}
