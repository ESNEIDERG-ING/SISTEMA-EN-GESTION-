package com.sistema.en.gestion.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ComisionMunicipalStrategyTest {
    private final ComisionMunicipalStrategy strategy = new ComisionMunicipalStrategy();

    @Test
    void aplicaTasaDeCali() {
        assertEquals(new BigDecimal("30.00"),
                strategy.calcular("Cali", new BigDecimal("1000.00")));
    }

    @Test
    void aplicaTasaPredeterminadaParaMunicipioNoConfigurado() {
        assertEquals(new BigDecimal("30.00"),
                strategy.calcular("Sevilla", new BigDecimal("1000.00")));
    }
}
