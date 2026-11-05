package com.sistema.en.gestion.service;

import com.sistema.en.gestion.model.Finca;
import com.sistema.en.gestion.model.Producto;
import com.sistema.en.gestion.repository.FincaRepository;
import com.sistema.en.gestion.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ProductoService {
    private final ProductoRepository productos;
    private final FincaRepository fincas;

    public ProductoService(ProductoRepository productos, FincaRepository fincas) {
        this.productos = productos;
        this.fincas = fincas;
    }

    public Producto publicar(Long fincaId, Producto producto) {
        Finca finca = fincas.findById(fincaId)
                .orElseThrow(() -> new NotFoundException("No se encontró la finca: " + fincaId));
        producto.setFinca(finca);
        producto.setMunicipio(finca.getMunicipio());
        return productos.save(producto);
    }

    @Transactional(readOnly = true)
    public List<Producto> listar() {
        return productos.findAll();
    }

    @Transactional(readOnly = true)
    public List<Producto> filtrar(String municipio, String categoria) {
        if (municipio != null && categoria != null) {
            return productos.findByMunicipioIgnoreCaseAndCategoriaIgnoreCase(municipio, categoria);
        }
        if (municipio != null) {
            return productos.findByMunicipioIgnoreCase(municipio);
        }
        if (categoria != null) {
            return productos.findByCategoriaIgnoreCase(categoria);
        }
        return productos.findAll();
    }
}
