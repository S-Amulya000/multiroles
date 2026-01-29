package com.example.multiroles.config;

import com.example.multiroles.entity.*;
import com.example.multiroles.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(UserRepository repo, PasswordEncoder encoder) {
        return args -> {

            // Create roles
            Role recruiter = new Role("RECRUITER");
            Role teamLead = new Role("TEAM_LEAD");

            // Create users
            User u1 = new User();
            u1.setEmail("recruiter@test.com");
            u1.setPassword(encoder.encode("1234"));
            u1.setRoles(Set.of(recruiter));

            User u2 = new User();
            u2.setEmail("teamlead@test.com");
            u2.setPassword(encoder.encode("1234"));
            u2.setRoles(Set.of(teamLead));

            User u3 = new User();
            u3.setEmail("hybrid@test.com");
            u3.setPassword(encoder.encode("1234"));
            u3.setRoles(Set.of(recruiter, teamLead));

            // Save all users (roles will cascade automatically)
            repo.saveAll(List.of(u1, u2, u3));

            System.out.println("Test users and roles inserted successfully!");
        };
    }
}