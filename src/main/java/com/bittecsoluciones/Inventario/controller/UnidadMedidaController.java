package com.bittecsoluciones.Inventario.controller;

import com.bittecsoluciones.Inventario.entity.UnidadMedida;
import com.bittecsoluciones.Inventario.service.UnidadMedidaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/unidades")
@RequiredArgsConstructor
@Tag(name = "Unidad de Medida", description = "Catálogo global de unidades (KG, UND, LT, etc.)")
public class UnidadMedidaController {
    private final UnidadMedidaService service;

    @PostMapping
    @Operation(summary = "Crear nueva unidad")
    public ResponseEntity<UnidadMedida> crear(@RequestBody UnidadMedida u) {
        return new ResponseEntity<>(service.guardar(u), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Listar todas las unidades")
    public ResponseEntity<List<UnidadMedida>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }
}
