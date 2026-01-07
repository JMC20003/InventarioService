package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.entity.ProductoImagen;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.ProductoImagenRepository;
import com.bittecsoluciones.Inventario.service.ProductoImagenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoImagenServiceImpl implements ProductoImagenService {
    private final ProductoImagenRepository repository;

    @Override public ProductoImagen guardar(ProductoImagen i) { return repository.save(i); }
    @Override public List<ProductoImagen> listarPorProducto(Long id) { return repository.findByProductoId(id); }
    @Override public void eliminar(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Imagen no encontrada");
        repository.deleteById(id);
    }
}
