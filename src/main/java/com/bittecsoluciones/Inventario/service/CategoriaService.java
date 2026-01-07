package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.dto.CategoriaRequestDTO;
import com.bittecsoluciones.Inventario.dto.CategoriaResponseDTO;
import java.util.List;

public interface CategoriaService {
    CategoriaResponseDTO guardar(CategoriaRequestDTO categoriaDTO);
    List<CategoriaResponseDTO> listarPorEmpresa(Long empresaId);
    List<CategoriaResponseDTO> listarPadresPorEmpresa(Long empresaId);
    CategoriaResponseDTO obtenerPorId(Long id);
    void eliminar(Long id);
}