package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.Menu;
import com.umg.seguridad.exception.ResourceNotFoundException;
import com.umg.seguridad.repository.MenuRepository;
import com.umg.seguridad.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;

    @Override
    public List<Menu> findAll() {
        return menuRepository.findAll();
    }

    @Override
    public Menu findById(Integer id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu no encontrado, id=" + id));
    }

    @Override
    public Menu create(Menu menu) {
        // TODO: validaciones de negocio antes de guardar
        return menuRepository.save(menu);
    }

    @Override
    public Menu update(Integer id, Menu menu) {
        Menu existente = findById(id);
        // TODO: copiar campos permitidos de menu sobre existente
        return menuRepository.save(existente);
    }

    @Override
    public void delete(Integer id) {
        Menu existente = findById(id);
        // TODO: verificar integridad referencial antes de eliminar
        menuRepository.delete(existente);
    }
}
