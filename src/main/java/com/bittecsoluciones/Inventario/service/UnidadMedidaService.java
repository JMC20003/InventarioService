package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.entity.UnidadMedida;
import java.util.List;

public interface UnidadMedidaService {
    UnidadMedida guardar(UnidadMedida unidad);
    List<UnidadMedida> listarTodas();
    UnidadMedida obtenerPorId(Long id);
    void eliminar(Long id);
}
