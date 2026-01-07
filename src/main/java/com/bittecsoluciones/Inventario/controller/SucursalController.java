package com.bittecsoluciones.Inventario.controller;

import com.bittecsoluciones.Inventario.entity.Sucursal;
import com.bittecsoluciones.Inventario.service.SucursalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sucursales")
@RequiredArgsConstructor
@Tag(name = "Sucursal", description = "Endpoints para la gestión de sucursales")
public class SucursalController {

    private final SucursalService sucursalService;

    @PostMapping
    @Operation(summary = "Crear una nueva sucursal")
    public ResponseEntity<Sucursal> crear(@RequestBody Sucursal sucursal) {
        return new ResponseEntity<>(sucursalService.guardar(sucursal), HttpStatus.CREATED);
    }

    @GetMapping("/empresa/{empresaId}")
    @Operation(summary = "Listar sucursales por ID de empresa")
    public ResponseEntity<List<Sucursal>> listarPorEmpresa(@PathVariable Long empresaId) {
        return ResponseEntity.ok(sucursalService.listarPorEmpresa(empresaId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una sucursal por ID")
    public ResponseEntity<Sucursal> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(sucursalService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una sucursal")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        sucursalService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}