package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Modulo;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.ModuloRepository;
import com.umg.seguridad.service.ModuloService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModuloServiceImpl implements ModuloService {

    private final ModuloRepository moduloRepository;

    @Override
    public List<Modulo> findAll() {
        return moduloRepository.findAll();
    }

    @Override
    public Modulo findById(Integer id) {
        return moduloRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Modulo no encontrado, id=" + id));
    }

    @Override
    public Modulo create(Modulo modulo) {
        // TODO: validaciones de negocio antes de guardar
        return moduloRepository.save(modulo);
    }

    @Override
    public Modulo update(Integer id, Modulo modulo) {
        Modulo existente = findById(id);
        // TODO: copiar campos permitidos de modulo sobre existente
        return moduloRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        Modulo existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        moduloRepository.delete(existente);
    }
}
