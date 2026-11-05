package com.sistema.en.gestion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.sistema.en.gestion.model.Finca;
import com.sistema.en.gestion.model.Producto;
import com.sistema.en.gestion.repository.FincaRepository;
import com.sistema.en.gestion.repository.ProductoRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productos;

    @Mock
    private FincaRepository fincas;

    @InjectMocks
    private ProductoService service;

    @Test
    void publicarGuardaProductoConLaFincaYMunicipio() {
        Finca finca = new Finca();
        finca.setMunicipio("Palmira");

        Producto producto = new Producto();

        when(fincas.findById(1L)).thenReturn(Optional.of(finca));
        when(productos.save(producto)).thenReturn(producto);

        Producto resultado = service.publicar(1L, producto);

        assertNotNull(resultado);
        assertEquals(finca, resultado.getFinca());
        assertEquals("Palmira", resultado.getMunicipio());
        verify(fincas).findById(1L);
        verify(productos).save(producto);
    }

    @Test
    void publicarConFincaInexistenteLanzaNotFound() {
        when(fincas.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                NotFoundException.class,
                () -> service.publicar(99L, new Producto())
        );
    }

    @Test
    void listarDevuelveTodosLosProductos() {
        List<Producto> lista = List.of(new Producto(), new Producto());
        when(productos.findAll()).thenReturn(lista);

        assertEquals(2, service.listar().size());
        verify(productos).findAll();
    }

    @Test
    void filtrarPorMunicipioYCategoria() {
        List<Producto> lista = List.of(new Producto());
        when(productos.findByMunicipioIgnoreCaseAndCategoriaIgnoreCase(
                "Palmira", "Frutas")).thenReturn(lista);

        assertEquals(1, service.filtrar("Palmira", "Frutas").size());

        verify(productos).findByMunicipioIgnoreCaseAndCategoriaIgnoreCase(
                "Palmira", "Frutas");
    }

    @Test
    void filtrarSoloPorMunicipio() {
        List<Producto> lista = List.of(new Producto());
        when(productos.findByMunicipioIgnoreCase("Palmira"))
                .thenReturn(lista);

        assertEquals(1, service.filtrar("Palmira", null).size());

        verify(productos).findByMunicipioIgnoreCase("Palmira");
    }

    @Test
    void filtrarSoloPorCategoria() {
        List<Producto> lista = List.of(new Producto());
        when(productos.findByCategoriaIgnoreCase("Frutas"))
                .thenReturn(lista);

        assertEquals(1, service.filtrar(null, "Frutas").size());

        verify(productos).findByCategoriaIgnoreCase("Frutas");
    }

    @Test
    void filtrarSinParametrosDevuelveTodos() {
        List<Producto> lista = List.of(new Producto(), new Producto());
        when(productos.findAll()).thenReturn(lista);

        assertEquals(2, service.filtrar(null, null).size());

        verify(productos).findAll();
    }
}
