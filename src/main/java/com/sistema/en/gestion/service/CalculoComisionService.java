package com.sistema.en.gestion.service;

import com.sistema.en.gestion.strategy.ComisionStrategy;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class CalculoComisionService {
    private final ComisionStrategy estrategia;

    public CalculoComisionService(ComisionStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public BigDecimal calcular(String municipio, BigDecimal valorVenta) {
        return estrategia.calcular(municipio, valorVenta);
    }
}
