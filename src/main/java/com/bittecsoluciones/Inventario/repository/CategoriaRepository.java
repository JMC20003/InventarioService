package com.bittecsoluciones.Inventario.repository;
import com.bittecsoluciones.Inventario.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    List<Categoria> findByEmpresaIdAndActivoTrue(Long empresaId);
    List<Categoria> findByCategoriaPadreIsNullAndEmpresaId(Long empresaId);
    List<Categoria> findByCategoriaPadreId(Long padreId);
}
