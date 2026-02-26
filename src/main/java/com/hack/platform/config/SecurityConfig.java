package com.hack.platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Bean
  SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    return http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
            .requestMatchers(HttpMethod.POST, "/api/teams/register").permitAll()
            .requestMatchers(HttpMethod.POST, "/api/participants/register").permitAll()
            .requestMatchers(HttpMethod.GET, "/api/participants/**").permitAll()

            .requestMatchers("/api/events/**").permitAll()
            .requestMatchers("/api/submissions/**").permitAll()

            // Only admin endpoints require login
            .requestMatchers("/admin/**").authenticated()

            .anyRequest().permitAll()
        )
        .httpBasic(Customizer.withDefaults())
        .build();
  }
  
  @Bean
  public UserDetailsService users(PasswordEncoder encoder) {
    UserDetails admin = User.builder()
        .username("admin")
        .password(encoder.encode("admin"))   // your login password
        .roles("ADMIN")
        .build();

    return new InMemoryUserDetailsManager(admin);
  }
}