package com.sistema.en.gestion.service.security;

import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.repository.AgricultorRepository;
import java.util.Collections;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AgricultorUserDetailsService implements UserDetailsService {

    private final AgricultorRepository agricultorRepository;

    public AgricultorUserDetailsService(
            AgricultorRepository agricultorRepository) {
        this.agricultorRepository = agricultorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String correo)
            throws UsernameNotFoundException {

        Agricultor agricultor = agricultorRepository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "No existe un agricultor con ese correo"));

        if (agricultor.getPasswordHash() == null
                || agricultor.getPasswordHash().isBlank()) {
            throw new UsernameNotFoundException(
                    "El agricultor debe configurar una contrasena");
        }

        return User.withUsername(agricultor.getCorreo())
                .password(agricultor.getPasswordHash())
                .authorities(Collections.emptyList())
                .build();
    }
}