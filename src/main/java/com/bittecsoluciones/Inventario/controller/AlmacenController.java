package com.bittecsoluciones.Inventario.controller;

import com.bittecsoluciones.Inventario.entity.Almacen;
import com.bittecsoluciones.Inventario.service.AlmacenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/almacenes")
@RequiredArgsConstructor
@Tag(name = "Almacén", description = "Gestión de depósitos físicos por sucursal")
public class AlmacenController {
    private final AlmacenService service;

    @PostMapping
    @Operation(summary = "Crear nuevo almacén")
    public ResponseEntity<Almacen> crear(@RequestBody Almacen a) {
        return new ResponseEntity<>(service.guardar(a), HttpStatus.CREATED);
    }

    @GetMapping("/sucursal/{sucursalId}")
    @Operation(summary = "Listar almacenes por sucursal")
    public ResponseEntity<List<Almacen>> listarPorSucursal(@PathVariable Long sucursalId) {
        return ResponseEntity.ok(service.listarPorSucursal(sucursalId));
    }
}
