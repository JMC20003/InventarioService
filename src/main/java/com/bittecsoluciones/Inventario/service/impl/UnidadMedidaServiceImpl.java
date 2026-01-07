package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.entity.UnidadMedida;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.UnidadMedidaRepository;
import com.bittecsoluciones.Inventario.service.UnidadMedidaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UnidadMedidaServiceImpl implements UnidadMedidaService {
    private final UnidadMedidaRepository repository;

    @Override public UnidadMedida guardar(UnidadMedida u) { return repository.save(u); }
    @Override public List<UnidadMedida> listarTodas() { return repository.findAll(); }
    @Override public UnidadMedida obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Unidad de medida no encontrada"));
    }
    @Override public void eliminar(Long id) { repository.delete(obtenerPorId(id)); }
}
