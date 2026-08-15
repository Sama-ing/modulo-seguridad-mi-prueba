package com.umg.seguridad.repository;

import com.umg.seguridad.entity.BitacoraAcceso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Igual que StatusUsuarioRepository: la llave real de BitacoraAcceso es
// Integer, no Long. El metodo findByUsuarioIdOrderByFechaHoraDesc que
// traia antes tampoco es valido -- BitacoraAcceso no tiene un campo
// "usuario" (relacion), tiene "idUsuario" (String simple, a proposito,
// ver el comentario en la entidad). Si necesitan listar la bitacora de
// un usuario especifico, el metodo correcto seria:
@Repository
public interface BitacoraAccesoRepository extends JpaRepository<BitacoraAcceso, Integer> {
    java.util.List<BitacoraAcceso> findByIdUsuarioOrderByFechaAccesoDesc(String idUsuario);
}
