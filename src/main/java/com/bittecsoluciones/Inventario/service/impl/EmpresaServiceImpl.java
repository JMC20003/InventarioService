package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.entity.Empresa;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.EmpresaRepository;
import com.bittecsoluciones.Inventario.service.EmpresaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaServiceImpl implements EmpresaService {
    private final EmpresaRepository empresaRepository;
    @Override @Transactional public Empresa guardar(Empresa e) { return empresaRepository.save(e); }
    @Override @Transactional(readOnly = true) public Empresa obtenerPorId(Long id) {
        return empresaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));
    }
    @Override @Transactional(readOnly = true) public List<Empresa> listarTodas() { return empresaRepository.findAll(); }
    @Override @Transactional public Empresa actualizar(Long id, Empresa det) {
        Empresa e = obtenerPorId(id); e.setNombre(det.getNombre()); return empresaRepository.save(e);
    }
    @Override @Transactional public void eliminar(Long id) { empresaRepository.delete(obtenerPorId(id)); }
}
