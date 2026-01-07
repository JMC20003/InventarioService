package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.dto.ProductoRequestDTO;
import com.bittecsoluciones.Inventario.dto.ProductoResponseDTO;
import java.util.List;

public interface ProductoService {
    ProductoResponseDTO guardar(ProductoRequestDTO productoDTO);
    ProductoResponseDTO obtenerPorId(Long id);
    List<ProductoResponseDTO> listarPorEmpresa(Long empresaId);
    ProductoResponseDTO obtenerPorCodigoInterno(Long empresaId, String codigo);
    List<ProductoResponseDTO> listarPorCategoria(Long categoriaId);
    ProductoResponseDTO actualizar(Long id, ProductoRequestDTO productoDTO);
    void eliminar(Long id);
}