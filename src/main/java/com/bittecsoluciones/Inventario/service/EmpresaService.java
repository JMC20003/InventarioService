package com.bittecsoluciones.Inventario.service;

import com.bittecsoluciones.Inventario.entity.Empresa;
import java.util.List;

public interface EmpresaService {
    Empresa guardar(Empresa empresa);
    Empresa obtenerPorId(Long id);
    List<Empresa> listarTodas();
    Empresa actualizar(Long id, Empresa empresa);
    void eliminar(Long id);
}
