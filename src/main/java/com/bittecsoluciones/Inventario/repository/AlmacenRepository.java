package com.bittecsoluciones.Inventario.repository;
import com.bittecsoluciones.Inventario.entity.Almacen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlmacenRepository extends JpaRepository<Almacen, Long> {
    List<Almacen> findBySucursalId(Long sucursalId);
}
