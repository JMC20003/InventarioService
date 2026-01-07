package com.bittecsoluciones.Inventario.entity;

import com.bittecsoluciones.Inventario.entity.enums.TipoUnidad;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "unidad_medida")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UnidadMedida {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String abreviatura;

    @Enumerated(EnumType.STRING)
    private TipoUnidad tipo;

    private Boolean activo = true;
}
