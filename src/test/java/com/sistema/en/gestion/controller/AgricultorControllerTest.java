package com.sistema.en.gestion.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.service.AgricultorService;
import com.sistema.en.gestion.service.security.JwtService;
import java.util.List;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(AgricultorController.class)
@AutoConfigureMockMvc(addFilters = false)
class AgricultorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AgricultorService service;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    void listarDevuelveCodigo200() throws Exception {
        when(service.listarTodos()).thenReturn(List.of(new Agricultor()));

        mockMvc.perform(get("/api/agricultores"))
                .andExpect(status().isOk());
    }

    @Test
    void registrarDatosInvalidosDevuelve400() throws Exception {
        Agricultor agricultor = new Agricultor();

        mockMvc.perform(post("/api/agricultores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(agricultor)))
                .andExpect(status().isBadRequest());
    }
}


