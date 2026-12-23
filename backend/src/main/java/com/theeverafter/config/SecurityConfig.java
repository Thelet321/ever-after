package com.theeverafter.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Placeholder security config for the infrastructure phase: everything is open.
 * Real authentication/authorization (admin vs. guest) is designed in a later phase.
 */
@Configuration
public class SecurityConfig {

    // Temporarily allows every request through, with no login check at all.
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }
}
