package com.umg.seguridad.security;

import com.umg.seguridad.entity.StatusUsuario;
import com.umg.seguridad.entity.Usuario;
import com.umg.seguridad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

/** Conecta la tabla USUARIO con Spring Security. */
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String idUsuario) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByIdUsuario(idUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + idUsuario));

        int idStatus = usuario.getStatusUsuario().getIdStatusUsuario();

        // Autoridad real basada en el ROL del usuario (ej. "ROLE_ADMINISTRADOR"),
        // en vez del "ROLE_USER" generico que traia antes.
        String autoridad = "ROLE_" + usuario.getRole().getNombre().toUpperCase().replace(" ", "_");

        return new User(
                usuario.getIdUsuario(),
                usuario.getPassword(),
                idStatus == StatusUsuario.ACTIVO,          // enabled
                true,                                       // accountNonExpired
                true,                                       // credentialsNonExpired
                idStatus != StatusUsuario.BLOQUEADO,        // accountNonLocked
                List.of(new SimpleGrantedAuthority(autoridad))
        );
    }
}
