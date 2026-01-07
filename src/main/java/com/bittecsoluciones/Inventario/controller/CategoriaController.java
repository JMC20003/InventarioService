package com.bittecsoluciones.Inventario.controller;

import com.bittecsoluciones.Inventario.dto.CategoriaRequestDTO;
import com.bittecsoluciones.Inventario.dto.CategoriaResponseDTO;
import com.bittecsoluciones.Inventario.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
@Tag(name = "Categoría", description = "Endpoints para la gestión de categorías")
public class CategoriaController {

    private final CategoriaService categoriaService;

    @PostMapping
    @Operation(summary = "Crear una nueva categoría")
    public ResponseEntity<CategoriaResponseDTO> crear(@RequestBody CategoriaRequestDTO categoriaDTO) {
        return new ResponseEntity<>(categoriaService.guardar(categoriaDTO), HttpStatus.CREATED);
    }

    @GetMapping("/empresa/{empresaId}")
    @Operation(summary = "Listar categorías por ID de empresa")
    public ResponseEntity<List<CategoriaResponseDTO>> listarPorEmpresa(@PathVariable Long empresaId) {
        return ResponseEntity.ok(categoriaService.listarPorEmpresa(empresaId));
    }

    @GetMapping("/empresa/{empresaId}/arbol")
    @Operation(summary = "Listar categorías en formato árbol (solo padres con sus hijos)")
    public ResponseEntity<List<CategoriaResponseDTO>> listarArbol(@PathVariable Long empresaId) {
        return ResponseEntity.ok(categoriaService.listarPadresPorEmpresa(empresaId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una categoría por ID")
    public ResponseEntity<CategoriaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una categoría (desactivación lógica)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
