package com.sistema.en.gestion.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class ComisionMunicipalStrategy implements ComisionStrategy {
    private static final Map<String, BigDecimal> TASAS = Map.of(
            "CALI", new BigDecimal("0.03"),
            "PALMIRA", new BigDecimal("0.025"),
            "BUGA", new BigDecimal("0.02"),
            "TULUA", new BigDecimal("0.02"));
    private static final BigDecimal TASA_PREDETERMINADA = new BigDecimal("0.03");

    @Override
    public BigDecimal calcular(String municipio, BigDecimal valorVenta) {
        BigDecimal tasa = TASAS.getOrDefault(municipio.trim().toUpperCase(), TASA_PREDETERMINADA);
        return valorVenta.multiply(tasa).setScale(2, RoundingMode.HALF_UP);
    }
}
