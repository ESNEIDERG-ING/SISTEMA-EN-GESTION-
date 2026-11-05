package com.sistema.en.gestion.controller;

import com.sistema.en.gestion.model.Finca;
import com.sistema.en.gestion.service.FincaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FincaController {
    private final FincaService service;

    public FincaController(FincaService service) {
        this.service = service;
    }

    @PostMapping("/agricultores/{agricultorId}/fincas")
    @ResponseStatus(HttpStatus.CREATED)
    public Finca registrar(@PathVariable Long agricultorId, @Valid @RequestBody Finca finca) {
        return service.registrar(agricultorId, finca);
    }

    @GetMapping("/agricultores/{agricultorId}/fincas")
    public List<Finca> listar(@PathVariable Long agricultorId) {
        return service.listarPorAgricultor(agricultorId);
    }
}
