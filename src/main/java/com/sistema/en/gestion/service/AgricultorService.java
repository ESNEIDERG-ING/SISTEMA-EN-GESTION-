package com.sistema.en.gestion.service;

import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.repository.AgricultorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class AgricultorService {
    private final AgricultorRepository repository;

    public AgricultorService(AgricultorRepository repository) {
        this.repository = repository;
    }

    public Agricultor registrar(Agricultor agricultor) {
        return repository.save(agricultor);
    }

    @Transactional(readOnly = true)
    public List<Agricultor> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Agricultor buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encontró el agricultor: " + id));
    }
}
