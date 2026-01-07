package com.bittecsoluciones.Inventario.dto;

import lombok.Data;
import java.util.List;

@Data
public class CategoriaResponseDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Integer nivel;
    private Boolean activo;
    // Solo devolvemos el ID y nombre del padre para evitar el bucle
    private Long categoriaPadreId;
    private String categoriaPadreNombre;
    // Devolvemos la lista de subcategorías pero como DTOs simples
    private List<CategoriaResponseDTO> subcategorias;
}
