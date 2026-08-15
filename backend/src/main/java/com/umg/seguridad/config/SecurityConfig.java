package com.umg.seguridad.config;

import com.umg.seguridad.security.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration        // Le dice a Spring: esta clase define beans/configuracion, cargala al iniciar
@EnableWebSecurity     // Activa la configuracion de seguridad de Spring
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Value("${app.cors.allowed-origins}")
    private String allowedOrigins;

    // Este bean es el que usa PasswordSecurityService para hashear/comparar passwords.
    // BCrypt agrega automaticamente un "salt" distinto cada vez, aunque
    // dos personas tengan el mismo password sus hashes se ven diferentes.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())   // CSRF protege sesiones con cookies; con JWT stateless no aplica
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))  // "no guardes sesiones, cada request se autentica solo con su token"
                .authorizeHttpRequests(auth -> auth
                        // /login es publico: nadie tiene token TODAVIA cuando intenta entrar
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers("/actuator/health").permitAll()
                        // TODO lo demas exige estar autenticado (esto resuelve la Prueba #4 del CU-001)
                        .anyRequest().authenticated()
                )
                // Inserta nuestro filtro JWT ANTES del filtro estandar de Spring Security
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // Configura que origenes (dominios/puertos) pueden llamar a este backend.
    // Sin esto, el navegador bloquea las llamadas de Angular (localhost:4200)
    // hacia el backend (localhost:8080) por politica de CORS del navegador.
    private CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of(allowedOrigins.split(",")));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}