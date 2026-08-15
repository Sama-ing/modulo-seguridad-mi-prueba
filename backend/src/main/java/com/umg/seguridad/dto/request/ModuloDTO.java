package com.umg.seguridad.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModuloDTO {
    private Integer idModulo;
    private String nombre;
    private Integer ordenMenu;
    private List<MenuDTO> menus;   // los menus YA filtrados
}