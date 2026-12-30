package com.newvision.NewVisionBackend.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminUserDetailsService {

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password:}")
    private String adminPassword;
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder) {

        System.out.println("ADMIN USERNAME: " + adminUsername);
        System.out.println("ADMIN PASSWORD LOADED: " +
                (adminPassword != null && !adminPassword.isBlank()));
        String encodedPassword = passwordEncoder.encode(adminPassword);

        System.out.println("PASSWORD MATCH TEST: "
                + passwordEncoder.matches(adminPassword, encodedPassword));
        System.out.println("ADMIN USERNAME LOADED: ["
                + adminUsername + "]");

        System.out.println("ADMIN PASSWORD LENGTH: "
                + (adminPassword == null
                ? "NULL" : adminPassword.length()));
        
        System.out.println("ACTIVE PROFILES: "
                + System.getProperty("spring.profiles.active"));

        System.out.println("CONFIG LOCATION: "
                + System.getProperty("spring.config.location"));

        System.out.println("CONFIG ADDITIONAL LOCATION: "
                + System.getProperty("spring.config.additional-location"));

        UserDetails admin = User.builder()
                .username(adminUsername)
                .password(encodedPassword)
                .roles("ADMIN")
                .build();

        return new org.springframework.security.provisioning
                .InMemoryUserDetailsManager(admin);
    }
}
