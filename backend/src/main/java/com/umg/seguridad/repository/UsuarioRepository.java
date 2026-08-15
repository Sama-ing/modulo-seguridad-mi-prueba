package com.umg.seguridad.repository;

import com.umg.seguridad.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// <Usuario, String> porque el @Id de Usuario es String (el username), no Integer
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    // Optional<Usuario> en vez de Usuario directo: obliga a quien llame
    // este metodo a manejar explicitamente el caso "no existe" (Optional.empty())
    // en vez de arriesgarse a un NullPointerException si se le olvida el if.
    Optional<Usuario> findByIdUsuario(String idUsuario);
}