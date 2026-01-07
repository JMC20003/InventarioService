package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.dto.CategoriaRequestDTO;
import com.bittecsoluciones.Inventario.dto.CategoriaResponseDTO;
import com.bittecsoluciones.Inventario.entity.Categoria;
import com.bittecsoluciones.Inventario.entity.Empresa;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.CategoriaRepository;
import com.bittecsoluciones.Inventario.repository.EmpresaRepository;
import com.bittecsoluciones.Inventario.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final EmpresaRepository empresaRepository;

    @Override
    @Transactional
    public CategoriaResponseDTO guardar(CategoriaRequestDTO dto) {
        Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));

        Categoria categoria = Categoria.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .empresa(empresa)
                .nivel(dto.getNivel() != null ? dto.getNivel() : 1)
                .activo(true)
                .build();

        if (dto.getCategoriaPadreId() != null) {
            Categoria padre = categoriaRepository.findById(dto.getCategoriaPadreId())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoría padre no encontrada"));
            categoria.setCategoriaPadre(padre);
        }

        return mapToDTO(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> listarPorEmpresa(Long empresaId) {
        return categoriaRepository.findByEmpresaIdAndActivoTrue(empresaId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> listarPadresPorEmpresa(Long empresaId) {
        return categoriaRepository.findByCategoriaPadreIsNullAndEmpresaId(empresaId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponseDTO obtenerPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
        return mapToDTO(categoria);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Categoria c = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
        c.setActivo(false);
        categoriaRepository.save(c);
    }

    // Método de mapeo de Entidad a DTO
    private CategoriaResponseDTO mapToDTO(Categoria entity) {
        CategoriaResponseDTO dto = new CategoriaResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        dto.setNivel(entity.getNivel());
        dto.setActivo(entity.getActivo());
        
        if (entity.getCategoriaPadre() != null) {
            dto.setCategoriaPadreId(entity.getCategoriaPadre().getId());
            dto.setCategoriaPadreNombre(entity.getCategoriaPadre().getNombre());
        }
        
        if (entity.getSubcategorias() != null && !entity.getSubcategorias().isEmpty()) {
            dto.setSubcategorias(entity.getSubcategorias().stream()
                .filter(Categoria::getActivo) // Solo subcategorías activas
                .map(this::mapToDTO)
                .collect(Collectors.toList()));
        }
        
        return dto;
    }
}