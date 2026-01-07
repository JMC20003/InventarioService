package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.entity.Categoria;
import java.util.List;

public interface CategoriaService {
    Categoria guardar(Categoria categoria);
    List<Categoria> listarPorEmpresa(Long empresaId);
    List<Categoria> listarPadresPorEmpresa(Long empresaId);
    Categoria obtenerPorId(Long id);
    void eliminar(Long id);
}
