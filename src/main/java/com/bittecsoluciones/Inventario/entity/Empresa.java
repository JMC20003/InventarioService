package com.bittecsoluciones.Inventario.entity;

import com.bittecsoluciones.Inventario.entity.enums.TipoNegocio;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "empresa")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Empresa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 200)
    private String nombre;
    @Enumerated(EnumType.STRING)
    private TipoNegocio tipoNegocio;
    private String ruc;
    private String direccion;
    private String telefono;
    private String email;
    @Builder.Default
    private Boolean activo = true;
    @CreationTimestamp @Column(updatable = false)
    private LocalDateTime fechaCreacion;
    @UpdateTimestamp
    private LocalDateTime fechaActualizacion;
}
