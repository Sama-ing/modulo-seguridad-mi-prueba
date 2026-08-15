package com.umg.seguridad.dto.request;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuDTO {
    private Integer idMenu;
    private String nombre;
    private Integer ordenMenu;
    private List<OpcionDTO> opciones;   // las opciones YA filtradas por permiso
}