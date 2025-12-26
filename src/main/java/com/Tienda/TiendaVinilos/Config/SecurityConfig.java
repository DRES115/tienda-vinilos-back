package com.Tienda.TiendaVinilos.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                // 🔒 CSRF OFF (API REST)
                .csrf(csrf -> csrf.disable())

                // 🧠 STATELESS
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth

                        // 🌐 CORS / PREFLIGHT
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // 🔓 AUTH + ERROR
                        .requestMatchers("/auth/**", "/error").permitAll()

                        // 🛒 CHECKOUT (SOLO CLIENTE)
                        .requestMatchers(HttpMethod.POST, "/pedido/checkout")
                        .hasAuthority("ROLE_CLIENTE")

                        // 📦 PEDIDOS
                        .requestMatchers(HttpMethod.GET, "/pedido/**")
                        .hasAnyAuthority("ROLE_CLIENTE", "ROLE_ADMIN")

                        .requestMatchers(HttpMethod.POST, "/pedido/**")
                        .hasAnyAuthority("ROLE_CLIENTE", "ROLE_ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/pedido/**")
                        .hasAuthority("ROLE_ADMIN")

                        // 👤 CLIENTE
                        .requestMatchers("/CLIENTE/**")
                        .hasAuthority("ROLE_CLIENTE")

                        // 👑 ADMIN
                        .requestMatchers("/ADMIN/**")
                        .hasAuthority("ROLE_ADMIN")

                        // 🔐 TODO LO DEMÁS
                        .anyRequest().authenticated()
                )

                // ❌ DESACTIVAMOS MÉTODOS CLÁSICOS
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable())

                // 🔥 JWT FILTER
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                )

                .build();
    }
}
