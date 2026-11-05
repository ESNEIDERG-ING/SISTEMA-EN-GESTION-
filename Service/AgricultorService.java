
package com.sistema.en.gestion.service;

import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.repository.AgricultorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AgricultorService {

    private final AgricultorRepository agricultorRepository;

    public AgricultorService(AgricultorRepository agricultorRepository) {
        this.agricultorRepository = agricultorRepository;
    }

    public Agricultor registrar(Agricultor agricultor) {
        return agricultorRepository.save(agricultor);
    }

    @Transactional(readOnly = true)
    public List<Agricultor> listarTodos() {
        return agricultorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Agricultor buscarPorId(Long id) {
        return agricultorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "No se encontró el agricultor con ID: " + id));
    }
}
