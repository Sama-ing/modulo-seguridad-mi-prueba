package com.umg.seguridad.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OpcionDTO {
    private Integer idOpcion;
    private String nombre;
    private String pagina;       // ruta de Angular
    private Integer ordenMenu;

    // Estos 5 booleanos le dicen al frontend que boton mostrar habilitado
    // o deshabilitado en la pantalla final (Requerimiento de RBAC, seccion 8)
    private boolean alta;
    private boolean baja;
    private boolean cambio;
    private boolean imprimir;
    private boolean exportar;
}