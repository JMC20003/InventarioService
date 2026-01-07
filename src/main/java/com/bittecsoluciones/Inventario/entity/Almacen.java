package com.bittecsoluciones.Inventario.entity;

import com.bittecsoluciones.Inventario.entity.enums.TipoAlmacen;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "almacen")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Almacen {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_id", nullable = false)
    private Sucursal sucursal;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String codigo;

    @Enumerated(EnumType.STRING)
    private TipoAlmacen tipo;

    private String descripcion;
    private BigDecimal capacidadMaxima;
    private Boolean activo = true;

    @CreationTimestamp
    private LocalDateTime fechaCreacion;
}
