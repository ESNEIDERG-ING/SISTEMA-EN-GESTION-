package com.sistema.en.gestion.strategy;

import java.math.BigDecimal;

public interface ComisionStrategy {
    BigDecimal calcular(String municipio, BigDecimal valorVenta);
}
