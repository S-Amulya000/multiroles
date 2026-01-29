package com.example.multiroles.security;

import org.springframework.context.annotation.*;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.*;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/candidate/**").hasAnyRole("RECRUITER", "TEAM_LEAD")
                        .requestMatchers("/requirement/**").hasRole("TEAM_LEAD")
                        .anyRequest().authenticated()
                )
        .httpBasic(Customizer.withDefaults()); // simple login

        return http.build();
    }
}
