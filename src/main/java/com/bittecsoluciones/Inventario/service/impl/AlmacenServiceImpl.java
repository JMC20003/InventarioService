package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.entity.Almacen;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.AlmacenRepository;
import com.bittecsoluciones.Inventario.service.AlmacenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlmacenServiceImpl implements AlmacenService {
    private final AlmacenRepository repository;

    @Override public Almacen guardar(Almacen a) { return repository.save(a); }
    @Override public List<Almacen> listarPorSucursal(Long id) { return repository.findBySucursalId(id); }
    @Override public Almacen obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Almacén no encontrado"));
    }
    @Override public void eliminar(Long id) { repository.delete(obtenerPorId(id)); }
}
