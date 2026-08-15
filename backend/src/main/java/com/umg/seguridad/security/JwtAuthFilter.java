package com.umg.seguridad.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor   // Lombok: genera un constructor con los campos "final" de abajo (inyeccion de dependencias)
public class JwtAuthFilter extends OncePerRequestFilter {   // OncePerRequestFilter = se ejecuta 1 vez por request, garantizado

    private static final String HEADER = "Authorization";
    private static final String PREFIX = "Bearer ";   // el formato estandar es "Bearer <token>"

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                     @NonNull HttpServletResponse response,
                                     @NonNull FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader(HEADER);

        // Si no viene el header, o no tiene el formato esperado, dejamos
        // pasar el request SIN autenticar -- SecurityConfig decidira si
        // esa ruta requiere autenticacion o no (ej. /login si la deja pasar)
        if (header == null || !header.startsWith(PREFIX)) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(PREFIX.length());   // le quita el "Bearer " del inicio

        try {
            String idUsuario = jwtUtil.extractUsuario(token);

            // Solo autentica si: hay un usuario en el token, Y no hay ya
            // una autenticacion puesta en este request, Y el token es valido
            if (idUsuario != null && SecurityContextHolder.getContext().getAuthentication() == null
                    && jwtUtil.isTokenValid(token, idUsuario)) {

                // Esto es lo que "marca" el request como autenticado para
                // el resto de Spring Security -- de aqui en adelante,
                // authentication.getName() va a devolver el idUsuario.
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        idUsuario, null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
                authToken.setDetails(request);
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        } catch (JwtException | IllegalArgumentException ex) {
            // Token invalido, corrupto o expirado -- no autenticamos,
            // dejamos que Spring Security responda 401/403 mas adelante
        }

        filterChain.doFilter(request, response);   // SIEMPRE se llama al final, para que el request siga su camino
    }
}