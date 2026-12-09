package com.learnspringboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {


    // create password encoder class
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    //we have configured authentication
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        // GET --> USER and ADMIN
                        .requestMatchers(HttpMethod.GET, "/api/students/**")
                        .hasAnyRole("USER", "ADMIN")
                        // ADMIN CAN DO
                        .requestMatchers(HttpMethod.POST, "/api/students/**")
                        .hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/students/**")
                        .hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/api/students/**")
                        .hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/students/**")
                        .hasAnyRole("ADMIN")
                        // ANY OTHER REQUEST
                        .anyRequest().authenticated()
                ).httpBasic(Customizer.withDefaults());
        // enable basic authentication

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        // normal user
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder().encode("password"))
//                .password("{noop}password") // noop - no operation on password like not apply any hashing
                .roles("USER")
                .build();

        //admin
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);

    }

}
