package com.example.ss18b3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(HttpMethod.POST,
                                "/api/orders")
                        .hasRole("CUSTOMER")

                        .requestMatchers("/api/orders/my")
                        .hasRole("CUSTOMER")

                        .requestMatchers(HttpMethod.GET,
                                "/api/orders")
                        .hasAnyRole("STAFF", "ADMIN")

                        .requestMatchers(HttpMethod.PUT,
                                "/api/orders/*/status")
                        .hasRole("STAFF")

                        .anyRequest()
                        .authenticated()
                )
                .httpBasic(httpBasic -> {})
                .build();
    }
}