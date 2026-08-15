package com.umg.seguridad.repository;

import com.umg.seguridad.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuRepository extends JpaRepository<Menu, Integer> {
    // Trae los menus de UN modulo especifico, ya ordenados
    List<Menu> findByModulo_IdModuloOrderByOrdenMenuAsc(Integer idModulo);
}