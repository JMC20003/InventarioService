package com.bittecsoluciones.Inventario.controller;

import com.bittecsoluciones.Inventario.entity.ProductoImagen;
import com.bittecsoluciones.Inventario.service.ProductoImagenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/producto-imagenes")
@RequiredArgsConstructor
@Tag(name = "Producto Imagen", description = "Gestión de galería de imágenes por producto")
public class ProductoImagenController {
    private final ProductoImagenService service;

    @PostMapping
    @Operation(summary = "Agregar imagen a un producto")
    public ResponseEntity<ProductoImagen> crear(@RequestBody ProductoImagen i) {
        return new ResponseEntity<>(service.guardar(i), HttpStatus.CREATED);
    }

    @GetMapping("/producto/{productoId}")
    @Operation(summary = "Listar imágenes de un producto")
    public ResponseEntity<List<ProductoImagen>> listarPorProducto(@PathVariable Long productoId) {
        return ResponseEntity.ok(service.listarPorProducto(productoId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una imagen")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
