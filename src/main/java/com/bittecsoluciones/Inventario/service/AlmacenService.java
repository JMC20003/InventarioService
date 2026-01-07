package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.entity.Almacen;
import java.util.List;

public interface AlmacenService {
    Almacen guardar(Almacen almacen);
    List<Almacen> listarPorSucursal(Long sucursalId);
    Almacen obtenerPorId(Long id);
    void eliminar(Long id);
}
