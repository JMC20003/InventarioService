package com.bittecsoluciones.Inventario.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "producto_imagen")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductoImagen {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    private String urlImagen;
    private Boolean esPrincipal = false;
}
