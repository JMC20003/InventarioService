package com.bittecsoluciones.Inventario.controller;

import com.bittecsoluciones.Inventario.entity.Empresa;
import com.bittecsoluciones.Inventario.service.EmpresaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/empresas")
@RequiredArgsConstructor
@Tag(name = "Empresa", description = "Endpoints para la gestión de empresas")
public class EmpresaController {

    private final EmpresaService empresaService;

    @PostMapping
    @Operation(summary = "Crear una nueva empresa")
    public ResponseEntity<Empresa> crear(@RequestBody Empresa empresa) {
        return new ResponseEntity<>(empresaService.guardar(empresa), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Listar todas las empresas")
    public ResponseEntity<List<Empresa>> listar() {
        return ResponseEntity.ok(empresaService.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una empresa por ID")
    public ResponseEntity<Empresa> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(empresaService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una empresa")
    public ResponseEntity<Empresa> actualizar(@PathVariable Long id, @RequestBody Empresa empresa) {
        return ResponseEntity.ok(empresaService.actualizar(id, empresa));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una empresa")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        empresaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}