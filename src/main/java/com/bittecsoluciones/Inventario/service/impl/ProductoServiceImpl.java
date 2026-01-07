package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.entity.Producto;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.ProductoRepository;
import com.bittecsoluciones.Inventario.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    @Override @Transactional public Producto guardar(Producto p) { return productoRepository.save(p); }
    @Override @Transactional(readOnly = true) public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
    }
    @Override @Transactional(readOnly = true) public List<Producto> listarPorEmpresa(Long id) { return productoRepository.findByEmpresaId(id); }
    @Override @Transactional(readOnly = true) public Producto obtenerPorCodigoInterno(Long id, String cod) {
        return productoRepository.findByEmpresaIdAndCodigoInterno(id, cod).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
    }
    @Override @Transactional public Producto actualizar(Long id, Producto det) {
        Producto p = obtenerPorId(id); p.setNombre(det.getNombre()); return productoRepository.save(p);
    }
    @Override @Transactional public void eliminar(Long id) {
        Producto p = obtenerPorId(id); p.setActivo(false); productoRepository.save(p);
    }
}
