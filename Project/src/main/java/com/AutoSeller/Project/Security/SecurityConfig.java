package com.AutoSeller.Project.Security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth
                // Registro público
                .requestMatchers(HttpMethod.POST, "/auto_seller/V1/customer").permitAll()
                .requestMatchers(HttpMethod.POST, "/auto_seller/V1/seller").permitAll()

                // Login público
                .requestMatchers(HttpMethod.POST, "/auto_seller/V1/auth/login").permitAll()

                // Búsqueda de vehículos pública
                .requestMatchers(HttpMethod.GET, "/auto_seller/V1/vehicle/**").permitAll()

                
                .requestMatchers(
                    "/swagger-ui.html", "/swagger-ui/**", "/api-docs/**"
                ).permitAll()

                // Actuator health check
                .requestMatchers("/actuator/health").permitAll()

                // Todo lo demás requiere autenticación
                .anyRequest().authenticated()
            )
            // Añadir el filtro JWT antes del filtro de autenticación estándar
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}