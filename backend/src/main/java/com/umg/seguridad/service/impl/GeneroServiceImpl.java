package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Genero;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.GeneroRepository;
import com.umg.seguridad.service.GeneroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GeneroServiceImpl implements GeneroService {

    private final GeneroRepository generoRepository;

    @Override
    public List<Genero> findAll() {
        return generoRepository.findAll();
    }

    @Override
    public Genero findById(Integer id) {
        return generoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genero no encontrado, id=" + id));
    }

    @Override
    public Genero create(Genero genero) {
        // TODO: validaciones de negocio antes de guardar
        return generoRepository.save(genero);
    }

    @Override
    public Genero update(Integer id, Genero genero) {
        Genero existente = findById(id);
        // TODO: copiar campos permitidos de genero sobre existente
        return generoRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        Genero existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        generoRepository.delete(existente);
    }
}
