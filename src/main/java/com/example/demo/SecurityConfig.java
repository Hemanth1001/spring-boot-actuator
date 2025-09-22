package com.example.demo;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Only allow authenticated users to access actuator endpoints
                .requestMatchers("/actuator/**").hasRole("ACTUATOR")
                // Other requests are public
                .anyRequest().permitAll()
            )
            .httpBasic() // enable HTTP Basic auth
            .and()
            .csrf().disable(); // optional, for non-browser clients

        return http.build();
    }
}

