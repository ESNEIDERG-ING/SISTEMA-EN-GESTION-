package com.sistema.en.gestion.controller;

import com.sistema.en.gestion.model.Producto;
import com.sistema.en.gestion.service.ProductoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @PostMapping("/finca/{fincaId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Producto publicar(@PathVariable Long fincaId, @Valid @RequestBody Producto producto) {
        return service.publicar(fincaId, producto);
    }

    @GetMapping
    public List<Producto> listar(
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String categoria) {
        return service.filtrar(municipio, categoria);
    }
}
