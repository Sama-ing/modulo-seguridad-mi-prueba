package com.umg.seguridad.repository;

import com.umg.seguridad.entity.Modulo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModuloRepository extends JpaRepository<Modulo, Integer> {
    // Trae TODOS los modulos, ordenados por su columna OrdenMenu
    List<Modulo> findAllByOrderByOrdenMenuAsc();
}