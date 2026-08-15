package com.umg.seguridad.repository;

import com.umg.seguridad.entity.StatusUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Antes decia <StatusUsuario, Long> -- la llave real es Integer (columna
// SERIAL en Postgres). Con Long, AuthServiceImpl no compilaba al llamar
// getReferenceById(StatusUsuario.BLOQUEADO) con un int.
@Repository
public interface StatusUsuarioRepository extends JpaRepository<StatusUsuario, Integer> {
}
