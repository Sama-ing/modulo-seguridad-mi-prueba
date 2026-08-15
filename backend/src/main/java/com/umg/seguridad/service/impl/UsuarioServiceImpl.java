package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Usuario;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.UsuarioRepository;
import com.umg.seguridad.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario findById(String id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado, id=" + id));
    }

    @Override
    public Usuario create(Usuario usuario) {
        // TODO: validaciones de negocio antes de guardar
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario update(String id, Usuario usuario) {
        Usuario existente = findById(id);
        // TODO: copiar campos permitidos de usuario sobre existente
        return usuarioRepository.save(existente);
    }

    @Override
    public void delete(String id) {
        Usuario existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        usuarioRepository.delete(existente);
    }
}
