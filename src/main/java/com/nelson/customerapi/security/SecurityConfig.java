package com.nelson.customerapi.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;



@Configuration
public class SecurityConfig {
  private final JwtFilter jwtFilter;

    // 🔹 Inyección del filtro
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            //  Desactiva CSRF (necesario para APIs)
            .csrf(csrf -> csrf.disable())

            // Configura seguridad de endpoints
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/login").permitAll() // público
                .anyRequest().authenticated()               // todo lo demás requiere token
            )

            // AQUÍ conectas tu JwtFilter
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
