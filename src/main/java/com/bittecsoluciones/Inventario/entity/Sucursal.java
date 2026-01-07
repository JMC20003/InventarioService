package com.bittecsoluciones.Inventario.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "sucursal")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Sucursal {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false, unique = true)
    private String codigo;
    private String direccion;
    private Boolean esPrincipal = false;
    private Boolean activo = true;
    @CreationTimestamp
    private LocalDateTime fechaCreacion;
}
