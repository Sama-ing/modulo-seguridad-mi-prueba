package com.umg.seguridad.repository;

import com.umg.seguridad.entity.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {
    // Antes decia findByEmpresaId(Long) -- Sucursal no tiene un campo
    // "empresaId" (tiene una relacion @ManyToOne "empresa"), y la llave
    // real de Empresa es Integer, no Long. El guion bajo navega la
    // relacion hasta su campo idEmpresa.
    java.util.List<Sucursal> findByEmpresa_IdEmpresa(Integer idEmpresa);
}
