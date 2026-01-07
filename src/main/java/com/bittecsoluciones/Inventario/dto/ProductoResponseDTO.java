package com.bittecsoluciones.Inventario.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoResponseDTO {
    private Long id;
    private String nombre;
    private String codigoInterno;
    private String codigoBarras;
    private String descripcion;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;
    private BigDecimal stockMinimo;
    private BigDecimal stockMaximo;
    private Boolean activo;

    // Datos simplificados de relaciones
    private Long categoriaId;
    private String categoriaNombre;
    private Long unidadMedidaId;
    private String unidadMedidaNombre;
    private Long empresaId;

    // Flags
    private Boolean esPerecedero;
    private Boolean requiereLote;
    private Boolean requiereReceta;
}
