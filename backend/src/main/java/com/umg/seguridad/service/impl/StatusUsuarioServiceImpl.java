package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.StatusUsuario;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.StatusUsuarioRepository;
import com.umg.seguridad.service.StatusUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatusUsuarioServiceImpl implements StatusUsuarioService {

    private final StatusUsuarioRepository statusUsuarioRepository;

    @Override
    public List<StatusUsuario> findAll() {
        return statusUsuarioRepository.findAll();
    }

    @Override
    public StatusUsuario findById(Integer id) {
        return statusUsuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("StatusUsuario no encontrado, id=" + id));
    }

    @Override
    public StatusUsuario create(StatusUsuario statusUsuario) {
        // TODO: validaciones de negocio antes de guardar
        return statusUsuarioRepository.save(statusUsuario);
    }

    @Override
    public StatusUsuario update(Integer id, StatusUsuario statusUsuario) {
        StatusUsuario existente = findById(id);
        // TODO: copiar campos permitidos de statusUsuario sobre existente
        return statusUsuarioRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        StatusUsuario existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        statusUsuarioRepository.delete(existente);
    }
}
