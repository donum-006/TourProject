package com.example.TourProject.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf ->csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET,"/destination","/destination/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/destination","/destination/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,"/destination","/destination/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/destination","/destination/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/destination", "/destination/**").hasRole("ADMIN")
                        // for sign up
                        .requestMatchers("/error").permitAll()
                        .requestMatchers(HttpMethod.POST,"/auth/signup").permitAll()
                        .requestMatchers(HttpMethod.POST,"/auth/signup/admin").hasRole("ADMIN")
                        .requestMatchers("/tours/**").authenticated()
                        .anyRequest().authenticated());
        http.httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
