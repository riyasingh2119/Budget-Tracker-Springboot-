package com.example.Budget_tracker.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.http.SessionCreationPolicy;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    // This makes the PasswordEncoder available to your AuthService!
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); 
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for APIs
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Allow anyone to access the Login and Sign Up pages
                .requestMatchers("/api/auth/**").permitAll()
                
                // --- NEW ROLE-BASED SECURITY RULES ---
                // Managers and Owners can record daily revenue
                .requestMatchers("/api/revenue").hasAnyAuthority("ROLE_MANAGER", "ROLE_OWNER")
                
                // Only Owners can approve expenses and view financial reports
                .requestMatchers("/api/expenses/*/approve").hasAuthority("ROLE_OWNER")
                .requestMatchers("/api/reports/**").hasAuthority("ROLE_OWNER")
                
                // Require basic authentication for EVERYTHING else (like submitting an expense)
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}