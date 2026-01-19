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
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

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

        http
                // ✅ CORS usando el bean definido abajo
                .cors(cors -> {
                })

                // ✅ JWT → CSRF OFF
                .csrf(csrf -> csrf.disable())

                // ✅ API stateless
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // ✅ Autorización
                .authorizeHttpRequests(auth -> auth

                        // 🔓 Preflight
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // 🔓 Auth
                        .requestMatchers("/auth/**", "/error").permitAll()

                        // 🛒 PEDIDOS
                        .requestMatchers(HttpMethod.POST, "/pedido/checkout")
                        .hasAuthority("ROLE_CLIENTE")

                        .requestMatchers(HttpMethod.GET, "/pedido/**")
                        .hasAnyAuthority("ROLE_CLIENTE", "ROLE_ADMIN")

                        .requestMatchers(HttpMethod.POST, "/pedido/**")
                        .hasAnyAuthority("ROLE_CLIENTE", "ROLE_ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/pedido/**")
                        .hasAuthority("ROLE_ADMIN")

                        // 👤 CLIENTE
                        .requestMatchers("/cliente/**")
                        .hasAuthority("ROLE_CLIENTE")

                        // 🛠️ ADMIN
                        .requestMatchers("/admin/**")
                        .hasAuthority("ROLE_ADMIN")

                        // 🎵 CATÁLOGO PÚBLICO
                        .requestMatchers(HttpMethod.GET, "/vinilo/**", "/vinilos/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/artistas/**").permitAll()

                        // 🛠️ ARTISTAS ADMIN
                        .requestMatchers("/artistas/**")
                        .hasAuthority("ROLE_ADMIN")

                        // 🔒 Todo lo demás protegido
                        .anyRequest().authenticated()
                )

                // ❌ No login form ni basic
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable())

                // ✅ Filtro JWT
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}