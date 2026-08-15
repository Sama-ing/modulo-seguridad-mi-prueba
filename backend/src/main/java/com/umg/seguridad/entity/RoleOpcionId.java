package com.umg.seguridad.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

// NO lleva @Entity: no representa una tabla, solo empaqueta los 2
// valores que juntos forman la llave primaria de ROLE_OPCION.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleOpcionId implements Serializable {   // JPA exige Serializable en toda clase de ID

    // OJO: aqui son Integer (numeros simples), NO los objetos Role/Opcion
    // completos. JPA usa el tipo de la llave primaria de la entidad
    // relacionada (Role.idRole es Integer, Opcion.idOpcion es Integer).
    private Integer role;
    private Integer opcion;

    // equals()/hashCode() son OBLIGATORIOS aqui: Hibernate los usa para
    // saber si dos RoleOpcion son "el mismo registro" o no.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RoleOpcionId that)) return false;
        return Objects.equals(role, that.role) && Objects.equals(opcion, that.opcion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(role, opcion);
    }
}