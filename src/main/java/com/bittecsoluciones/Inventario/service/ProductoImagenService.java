package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.entity.ProductoImagen;
import java.util.List;

public interface ProductoImagenService {
    ProductoImagen guardar(ProductoImagen imagen);
    List<ProductoImagen> listarPorProducto(Long productoId);
    void eliminar(Long id);
}
