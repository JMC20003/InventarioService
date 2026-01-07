package com.bittecsoluciones.Inventario.controller;

import com.bittecsoluciones.Inventario.dto.ProductoRequestDTO;
import com.bittecsoluciones.Inventario.dto.ProductoResponseDTO;
import com.bittecsoluciones.Inventario.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
@Tag(name = "Producto", description = "Endpoints para la gestión del catálogo de productos")
public class ProductoController {

    private final ProductoService productoService;

    @PostMapping
    @Operation(summary = "Crear un nuevo producto")
    public ResponseEntity<ProductoResponseDTO> crear(@RequestBody ProductoRequestDTO productoDTO) {
        return new ResponseEntity<>(productoService.guardar(productoDTO), HttpStatus.CREATED);
    }

    @GetMapping("/empresa/{empresaId}")
    @Operation(summary = "Listar todos los productos de una empresa")
    public ResponseEntity<List<ProductoResponseDTO>> listarPorEmpresa(@PathVariable Long empresaId) {
        return ResponseEntity.ok(productoService.listarPorEmpresa(empresaId));
    }

    @GetMapping("/categoria/{categoriaId}")
    @Operation(summary = "Listar productos por categoría")
    public ResponseEntity<List<ProductoResponseDTO>> listarPorCategoria(@PathVariable Long categoriaId) {
        return ResponseEntity.ok(productoService.listarPorCategoria(categoriaId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un producto por ID")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @GetMapping("/empresa/{empresaId}/codigo/{codigo}")
    @Operation(summary = "Obtener un producto por código interno")
    public ResponseEntity<ProductoResponseDTO> obtenerPorCodigo(@PathVariable Long empresaId, @PathVariable String codigo) {
        return ResponseEntity.ok(productoService.obtenerPorCodigoInterno(empresaId, codigo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar los datos de un producto")
    public ResponseEntity<ProductoResponseDTO> actualizar(@PathVariable Long id, @RequestBody ProductoRequestDTO productoDTO) {
        return ResponseEntity.ok(productoService.actualizar(id, productoDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto (desactivación lógica)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
