package com.sistema.en.gestion.repository;

import com.sistema.en.gestion.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByMunicipioIgnoreCaseAndCategoriaIgnoreCase(String municipio, String categoria);
    List<Producto> findByMunicipioIgnoreCase(String municipio);
    List<Producto> findByCategoriaIgnoreCase(String categoria);
}
