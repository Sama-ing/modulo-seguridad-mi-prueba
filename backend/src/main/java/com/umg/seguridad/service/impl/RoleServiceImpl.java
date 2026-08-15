package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Role;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.RoleRepository;
import com.umg.seguridad.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role findById(Integer id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role no encontrado, id=" + id));
    }

    @Override
    public Role create(Role role) {
        // TODO: validaciones de negocio antes de guardar
        return roleRepository.save(role);
    }

    @Override
    public Role update(Integer id, Role role) {
        Role existente = findById(id);
        // TODO: copiar campos permitidos de role sobre existente
        return roleRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        Role existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        roleRepository.delete(existente);
    }
}
