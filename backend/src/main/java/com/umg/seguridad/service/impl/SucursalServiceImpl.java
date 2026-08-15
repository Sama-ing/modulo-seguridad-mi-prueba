package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Sucursal;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.SucursalRepository;
import com.umg.seguridad.service.SucursalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;

    @Override
    public List<Sucursal> findAll() {
        return sucursalRepository.findAll();
    }

    @Override
    public Sucursal findById(Integer id) {
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrado, id=" + id));
    }

    @Override
    public Sucursal create(Sucursal sucursal) {
        // TODO: validaciones de negocio antes de guardar
        return sucursalRepository.save(sucursal);
    }

    @Override
    public Sucursal update(Integer id, Sucursal sucursal) {
        Sucursal existente = findById(id);
        // TODO: copiar campos permitidos de sucursal sobre existente
        return sucursalRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        Sucursal existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        sucursalRepository.delete(existente);
    }
}
