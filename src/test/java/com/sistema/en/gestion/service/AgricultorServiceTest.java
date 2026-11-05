package com.sistema.en.gestion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.repository.AgricultorRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AgricultorServiceTest {
    @Mock
    private AgricultorRepository repository;

    @InjectMocks
    private AgricultorService service;

    @Test
    void registrarGuardaElAgricultor() {
        Agricultor agricultor = new Agricultor();
        agricultor.setNombres("Carlos");
        when(repository.save(agricultor)).thenReturn(agricultor);
        Agricultor resultado = service.registrar(agricultor);
        assertNotNull(resultado);
        assertEquals("Carlos", resultado.getNombres());
        verify(repository).save(agricultor);
    }

    @Test
    void listarDevuelveLosAgricultores() {
        when(repository.findAll()).thenReturn(List.of(new Agricultor(), new Agricultor()));
        assertEquals(2, service.listarTodos().size());
        verify(repository).findAll();
    }

    @Test
    void buscarDevuelveAgricultorExistente() {
        Agricultor agricultor = new Agricultor();
        when(repository.findById(7L)).thenReturn(Optional.of(agricultor));
        assertEquals(agricultor, service.buscarPorId(7L));
    }

    @Test
    void buscarInexistenteLanzaNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> service.buscarPorId(99L));
    }
}
