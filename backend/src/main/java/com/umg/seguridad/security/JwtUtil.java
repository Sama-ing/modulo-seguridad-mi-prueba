package com.umg.seguridad.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Component   // Registra esta clase como un "bean" de Spring, para poder inyectarla con @Autowired/constructor
public class JwtUtil {

    // @Value lee estos dos valores desde application.properties.
    // El secreto es la clave con la que se FIRMA el token -- si alguien
    // mas la conoce, puede fabricar tokens falsos. Nunca se sube a Git
    // en texto plano en un proyecto real (deberia ir en variable de entorno).
    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration-ms}")
    private long expirationMs;

    // Convierte el secreto (texto) en una llave criptografica utilizable
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Genera el token en el login exitoso
    public String generateToken(String idUsuario, String idRole) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationMs);   // ahora + tiempo de vida (ej. 1 hora)

        return Jwts.builder()
                .subject(idUsuario)                  // "de quien es este token" -- el username
                .claims(Map.of("idRole", idRole))     // datos extra que viajan dentro del token
                .issuedAt(now)                        // cuando se genero
                .expiration(expiry)                   // cuando deja de ser valido
                .signWith(getSigningKey())            // FIRMA el token con el secreto -- esto es lo que evita que alguien lo falsifique
                .compact();                           // convierte todo a el string final del token
    }

    // Saca el username de un token ya existente (sin la firma, no confiaria en esto)
    public String extractUsuario(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Compara: el username del token es el mismo que se espera, Y el token no ha expirado
    public boolean isTokenValid(String token, String idUsuario) {
        String username = extractUsuario(token);
        return username.equals(idUsuario) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    // Metodo generico para leer cualquier dato (claim) del token.
    // parseSignedClaims() ademas VERIFICA la firma -- si el token fue
    // modificado o no fue firmado con este mismo secreto, lanza excepcion aqui.
    private <T> T extractClaim(String token, Function<Claims, T> resolver) {
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return resolver.apply(claims);
    }
}