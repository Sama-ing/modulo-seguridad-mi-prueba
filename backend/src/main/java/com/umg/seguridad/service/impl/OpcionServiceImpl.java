package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Opcion;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.OpcionRepository;
import com.umg.seguridad.service.OpcionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OpcionServiceImpl implements OpcionService {

    private final OpcionRepository opcionRepository;

    @Override
    public List<Opcion> findAll() {
        return opcionRepository.findAll();
    }

    @Override
    public Opcion findById(Integer id) {
        return opcionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Opcion no encontrado, id=" + id));
    }

    @Override
    public Opcion create(Opcion opcion) {
        // TODO: validaciones de negocio antes de guardar
        return opcionRepository.save(opcion);
    }

    @Override
    public Opcion update(Integer id, Opcion opcion) {
        Opcion existente = findById(id);
        // TODO: copiar campos permitidos de opcion sobre existente
        return opcionRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        Opcion existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        opcionRepository.delete(existente);
    }
}
