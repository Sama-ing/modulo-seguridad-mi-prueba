package com.umg.seguridad.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * IMPORTANTE: el script semilla (Seguridad-SQL.sql) guarda los passwords
 * con MD5(), que ya no es seguro. Este servicio detecta si el hash
 * guardado es MD5 legado o BCrypt, valida contra el que corresponda, y
 * permite migrar a BCrypt en el primer login exitoso.
 *
 * Sin esto, un simple PasswordEncoder.matches() (BCryptPasswordEncoder)
 * lanza IllegalArgumentException al recibir un hash MD5, porque no
 * tiene el formato $2a$/$2b$/$2y$ que BCrypt espera.
 */
@Service
public class PasswordSecurityService {

    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    public boolean matches(String rawPassword, String storedHash) {
        if (isBCryptHash(storedHash)) {
            return bCryptPasswordEncoder.matches(rawPassword, storedHash);
        }
        if (isLegacyMd5Hash(storedHash)) {
            return md5Hex(rawPassword).equalsIgnoreCase(storedHash);
        }
        return false;
    }

    public String encode(String rawPassword) {
        return bCryptPasswordEncoder.encode(rawPassword);
    }

    public boolean isLegacyMd5Hash(String hash) {
        return hash != null && hash.matches("^[a-fA-F0-9]{32}$");
    }

    private boolean isBCryptHash(String hash) {
        return hash != null && (hash.startsWith("$2a$") || hash.startsWith("$2b$") || hash.startsWith("$2y$"));
    }

    private String md5Hex(String value) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(value.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("MD5 no disponible", e);
        }
    }
}
