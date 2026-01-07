package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.entity.Sucursal;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.SucursalRepository;
import com.bittecsoluciones.Inventario.service.SucursalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SucursalServiceImpl implements SucursalService {
    private final SucursalRepository sucursalRepository;
    @Override @Transactional public Sucursal guardar(Sucursal s) { return sucursalRepository.save(s); }
    @Override @Transactional(readOnly = true) public List<Sucursal> listarPorEmpresa(Long id) { return sucursalRepository.findByEmpresaId(id); }
    @Override @Transactional(readOnly = true) public Sucursal obtenerPorId(Long id) {
        return sucursalRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada"));
    }
    @Override @Transactional public void eliminar(Long id) { sucursalRepository.delete(obtenerPorId(id)); }
}
