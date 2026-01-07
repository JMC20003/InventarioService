package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.entity.Producto;
import java.util.List;

public interface ProductoService {
    Producto guardar(Producto producto);
    Producto obtenerPorId(Long id);
    List<Producto> listarPorEmpresa(Long empresaId);
    Producto obtenerPorCodigoInterno(Long empresaId, String codigo);
    Producto actualizar(Long id, Producto producto);
    void eliminar(Long id);
}
