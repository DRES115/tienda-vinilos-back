package com.Tienda.TiendaVinilos.Config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();

        boolean skip =
                path.equals("/auth/login") ||
                        path.equals("/auth/register") ||
                        path.equals("/auth/logout");

        if (skip) {
            System.out.println("⏭️ JWT FILTER SKIPPED → " + path);
        }

        return skip;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        System.out.println("🔥 JWT FILTER EJECUTADO → "
                + request.getMethod() + " " + request.getServletPath());

        String header = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (header == null || !header.startsWith("Bearer ")) {
            System.out.println("❌ JWT FILTER → No Authorization Bearer");
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(7);
        System.out.println("🔑 JWT TOKEN RECIBIDO");

        if (!jwtUtil.validarToken(token)) {
            System.out.println("❌ JWT FILTER → Token inválido");
            SecurityContextHolder.clearContext();
            filterChain.doFilter(request, response);
            return;
        }

        String email = jwtUtil.getEmailFromToken(token);
        String role = jwtUtil.getRoleFromToken(token);

        if (email == null || role == null) {
            System.out.println("❌ JWT FILTER → Email o role nulos");
            SecurityContextHolder.clearContext();
            filterChain.doFilter(request, response);
            return;
        }

        String authority = role.startsWith("ROLE_")
                ? role
                : "ROLE_" + role;

        System.out.println("✅ AUTH SET → email=" + email + " authority=" + authority);

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        List.of(new SimpleGrantedAuthority(authority))
                );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }
}
