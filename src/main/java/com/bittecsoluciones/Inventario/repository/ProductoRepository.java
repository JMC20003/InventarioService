package com.bittecsoluciones.Inventario.repository;
import com.bittecsoluciones.Inventario.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByEmpresaId(Long empresaId);
    Optional<Producto> findByEmpresaIdAndCodigoInterno(Long empresaId, String codigoInterno);
    List<Producto> findByCategoriaId(Long categoriaId);
    List<Producto> findByCategoriaIdIn(List<Long> categoriaIds);
}
