
package com.sistema.en.gestion.repository;

import com.sistema.en.gestion.model.Agricultor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgricultorRepository extends JpaRepository<Agricultor, Long> {

    Optional<Agricultor> findByCorreo(String correo);

    boolean existsByIdentificacion(String identificacion);
}
