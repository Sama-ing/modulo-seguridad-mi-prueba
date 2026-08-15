package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Empresa;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.EmpresaRepository;
import com.umg.seguridad.service.EmpresaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaServiceImpl implements EmpresaService {

    private final EmpresaRepository empresaRepository;

    @Override
    public List<Empresa> findAll() {
        return empresaRepository.findAll();
    }

    @Override
    public Empresa findById(Integer id) {
        return empresaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrado, id=" + id));
    }

    @Override
    public Empresa create(Empresa empresa) {
        // TODO: validaciones de negocio antes de guardar
        return empresaRepository.save(empresa);
    }

    @Override
    public Empresa update(Integer id, Empresa empresa) {
        Empresa existente = findById(id);
        // TODO: copiar campos permitidos de empresa sobre existente
        return empresaRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        Empresa existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        empresaRepository.delete(existente);
    }
}
