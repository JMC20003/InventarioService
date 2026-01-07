package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.dto.ProductoRequestDTO;
import com.bittecsoluciones.Inventario.dto.ProductoResponseDTO;
import com.bittecsoluciones.Inventario.entity.Categoria;
import com.bittecsoluciones.Inventario.entity.Empresa;
import com.bittecsoluciones.Inventario.entity.Producto;
import com.bittecsoluciones.Inventario.entity.UnidadMedida;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.CategoriaRepository;
import com.bittecsoluciones.Inventario.repository.EmpresaRepository;
import com.bittecsoluciones.Inventario.repository.ProductoRepository;
import com.bittecsoluciones.Inventario.repository.UnidadMedidaRepository;
import com.bittecsoluciones.Inventario.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final EmpresaRepository empresaRepository;
    private final CategoriaRepository categoriaRepository;
    private final UnidadMedidaRepository unidadMedidaRepository;

    @Override
    @Transactional
    public ProductoResponseDTO guardar(ProductoRequestDTO dto) {
        Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));
        
        UnidadMedida unidad = unidadMedidaRepository.findById(dto.getUnidadMedidaId())
                .orElseThrow(() -> new ResourceNotFoundException("Unidad de medida no encontrada"));

        Producto producto = Producto.builder()
                .nombre(dto.getNombre())
                .codigoInterno(dto.getCodigoInterno())
                .codigoBarras(dto.getCodigoBarras())
                .descripcion(dto.getDescripcion())
                .precioCompra(dto.getPrecioCompra())
                .precioVenta(dto.getPrecioVenta())
                .stockMinimo(dto.getStockMinimo())
                .stockMaximo(dto.getStockMaximo())
                .esPerecedero(dto.getEsPerecedero())
                .requiereLote(dto.getRequiereLote())
                .requiereReceta(dto.getRequiereReceta())
                .empresa(empresa)
                .unidadMedida(unidad)
                .activo(true)
                .build();

        if (dto.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
            producto.setCategoria(categoria);
        }

        return mapToDTO(productoRepository.save(producto));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        return mapToDTO(producto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> listarPorEmpresa(Long empresaId) {
        return productoRepository.findByEmpresaId(empresaId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerPorCodigoInterno(Long empresaId, String codigo) {
        Producto producto = productoRepository.findByEmpresaIdAndCodigoInterno(empresaId, codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        return mapToDTO(producto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> listarPorCategoria(Long categoriaId) {
        List<Long> allCategoryIds = new java.util.ArrayList<>();
        obtenerIdsCategoriasRecursivo(categoriaId, allCategoryIds);
        
        return productoRepository.findByCategoriaIdIn(allCategoryIds)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private void obtenerIdsCategoriasRecursivo(Long id, List<Long> ids) {
        ids.add(id);
        List<Categoria> hijas = categoriaRepository.findByCategoriaPadreId(id);
        for (Categoria hija : hijas) {
            obtenerIdsCategoriasRecursivo(hija.getId(), ids);
        }
    }

    @Override
    @Transactional
    public ProductoResponseDTO actualizar(Long id, ProductoRequestDTO dto) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecioCompra(dto.getPrecioCompra());
        producto.setPrecioVenta(dto.getPrecioVenta());
        producto.setStockMinimo(dto.getStockMinimo());
        producto.setStockMaximo(dto.getStockMaximo());
        
        if (dto.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
            producto.setCategoria(categoria);
        }

        return mapToDTO(productoRepository.save(producto));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        producto.setActivo(false);
        productoRepository.save(producto);
    }

    private ProductoResponseDTO mapToDTO(Producto p) {
        ProductoResponseDTO dto = new ProductoResponseDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setCodigoInterno(p.getCodigoInterno());
        dto.setCodigoBarras(p.getCodigoBarras());
        dto.setDescripcion(p.getDescripcion());
        dto.setPrecioCompra(p.getPrecioCompra());
        dto.setPrecioVenta(p.getPrecioVenta());
        dto.setStockMinimo(p.getStockMinimo());
        dto.setStockMaximo(p.getStockMaximo());
        dto.setActivo(p.getActivo());
        dto.setEmpresaId(p.getEmpresa().getId());
        dto.setEsPerecedero(p.getEsPerecedero());
        dto.setRequiereLote(p.getRequiereLote());
        dto.setRequiereReceta(p.getRequiereReceta());
        
        if (p.getCategoria() != null) {
            dto.setCategoriaId(p.getCategoria().getId());
            dto.setCategoriaNombre(p.getCategoria().getNombre());
        }
        
        if (p.getUnidadMedida() != null) {
            dto.setUnidadMedidaId(p.getUnidadMedida().getId());
            dto.setUnidadMedidaNombre(p.getUnidadMedida().getNombre());
        }
        
        return dto;
    }
}