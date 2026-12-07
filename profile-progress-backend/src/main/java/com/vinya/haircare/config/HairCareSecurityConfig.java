
package com.vinya.haircare.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class HairCareSecurityConfig {

    @Bean
    public SecurityFilterChain hairCareSecurityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.ignoringRequestMatchers(
                "/api/haircare/**",
                "/api/customers/**",
                "/api/products/**"
            ))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/",
                    "/profile",
                    "/progress",
                    "/*.html",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/favicon.ico",
                    "/api/customers/**",
                    "/api/products/**"
                ).permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults());

        return http.build();
    }
}
