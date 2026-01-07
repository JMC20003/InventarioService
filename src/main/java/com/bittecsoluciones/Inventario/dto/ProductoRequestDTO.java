package com.bittecsoluciones.Inventario.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoRequestDTO {
    private String nombre;
    private String codigoInterno;
    private String codigoBarras;
    private String descripcion;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;
    private BigDecimal stockMinimo;
    private BigDecimal stockMaximo;
    
    // IDs de relaciones
    private Long empresaId;
    private Long categoriaId;
    private Long unidadMedidaId;

    // Flags opcionales
    private Boolean esPerecedero = false;
    private Boolean requiereLote = false;
    private Boolean requiereReceta = false;
}
