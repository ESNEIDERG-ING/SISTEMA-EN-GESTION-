package com.sistema.en.gestion.controller;

import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.service.AgricultorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/agricultores")
public class AgricultorController {

    private final AgricultorService agricultorService;

    public AgricultorController(AgricultorService agricultorService) {
        this.agricultorService = agricultorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agricultor registrar(@Valid @RequestBody Agricultor agricultor) {
        return agricultorService.registrar(agricultor);
    }

    @GetMapping
    public List<Agricultor> listarTodos() {
        return agricultorService.listarTodos();
    }

    @GetMapping("/{id}")
    public Agricultor buscarPorId(@PathVariable Long id) {
        return agricultorService.buscarPorId(id);
    }
}