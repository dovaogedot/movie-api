package com.dovaogedot.kmdb.configuration.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Creates <code>Admin</code> and <code>User</code> users with following permissions:
 * 
 * <ul>
 * <li> Admin: <code>/fill</code> </li>
 * <li> User: <code>/genres</code>, <code>/actors</code> and <code>/movies</code> </li>
 * <li> Guest: <code>/genres</code> and <code>/actors</code> </li>
 * </ul>
 * 
 * Credentials:
 * <ul>
 * <li> Admin: <code>admin:password</code> </li>
 * <li> User: <code>user:password</code> </li>
 * </ul>
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/api/fill/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST).hasAnyRole("USER", "ADMIN")
                .requestMatchers(HttpMethod.PATCH).hasAnyRole("USER", "ADMIN")
                .requestMatchers(HttpMethod.DELETE).hasAnyRole("USER", "ADMIN")
                .requestMatchers(HttpMethod.GET).permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());
        
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
            .username("user")
            .password(passwordEncoder().encode("password"))
            .roles("USER")
            .build();
        
        UserDetails admin = User.builder()
            .username("admin")
            .password(passwordEncoder().encode("password"))
            .roles("ADMIN", "USER")
            .build();
            
        return new InMemoryUserDetailsManager(user, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }    
}