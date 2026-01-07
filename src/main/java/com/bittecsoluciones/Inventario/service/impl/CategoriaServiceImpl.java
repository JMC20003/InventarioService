package com.bittecsoluciones.Inventario.service.impl;

import com.bittecsoluciones.Inventario.entity.Categoria;
import com.bittecsoluciones.Inventario.exception.ResourceNotFoundException;
import com.bittecsoluciones.Inventario.repository.CategoriaRepository;
import com.bittecsoluciones.Inventario.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaRepository categoriaRepository;
    @Override @Transactional public Categoria guardar(Categoria c) { return categoriaRepository.save(c); }
    @Override @Transactional(readOnly = true) public List<Categoria> listarPorEmpresa(Long id) { return categoriaRepository.findByEmpresaIdAndActivoTrue(id); }
    @Override @Transactional(readOnly = true) public List<Categoria> listarPadresPorEmpresa(Long id) { return categoriaRepository.findByCategoriaPadreIsNullAndEmpresaId(id); }
    @Override @Transactional(readOnly = true) public Categoria obtenerPorId(Long id) {
        return categoriaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
    }
    @Override @Transactional public void eliminar(Long id) {
        Categoria c = obtenerPorId(id); c.setActivo(false); categoriaRepository.save(c);
    }
}
