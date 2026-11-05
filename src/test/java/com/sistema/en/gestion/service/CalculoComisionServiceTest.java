package com.sistema.en.gestion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.sistema.en.gestion.strategy.ComisionStrategy;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CalculoComisionServiceTest {

    @Mock
    private ComisionStrategy estrategia;

    @InjectMocks
    private CalculoComisionService servicio;

    @Test
    void delegaElCalculoEnLaEstrategia() {
        BigDecimal valorVenta = new BigDecimal("1000.00");
        BigDecimal comisionEsperada = new BigDecimal("30.00");

        when(estrategia.calcular("Cali", valorVenta))
                .thenReturn(comisionEsperada);

        BigDecimal resultado = servicio.calcular("Cali", valorVenta);

        assertEquals(comisionEsperada, resultado);
        verify(estrategia).calcular("Cali", valorVenta);
    }
}