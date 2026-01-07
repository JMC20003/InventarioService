package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.entity.Sucursal;
import java.util.List;

public interface SucursalService {
    Sucursal guardar(Sucursal sucursal);
    List<Sucursal> listarPorEmpresa(Long empresaId);
    Sucursal obtenerPorId(Long id);
    void eliminar(Long id);
}
