package com.sistema.en.gestion.repository;

import com.sistema.en.gestion.model.Finca;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FincaRepository extends JpaRepository<Finca, Long> {
    List<Finca> findByAgricultorId(Long agricultorId);
}
