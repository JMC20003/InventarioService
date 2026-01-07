package com.bittecsoluciones.Inventario.dto;

import lombok.Data;

@Data
public class CategoriaRequestDTO {
    private String nombre;
    private String descripcion;
    private Long empresaId;
    private Long categoriaPadreId;
    private Integer nivel;
}
