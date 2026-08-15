package com.umg.seguridad.repository;

import com.umg.seguridad.entity.Opcion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OpcionRepository extends JpaRepository<Opcion, Integer> {
    // Trae las opciones de UN menu especifico, ya ordenadas
    List<Opcion> findByMenu_IdMenuOrderByOrdenMenuAsc(Integer idMenu);
}