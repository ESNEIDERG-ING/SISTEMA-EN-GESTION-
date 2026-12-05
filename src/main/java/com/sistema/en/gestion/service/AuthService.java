
package com.sistema.en.gestion.service;

import com.sistema.en.gestion.dto.auth.AuthResponse;
import com.sistema.en.gestion.dto.auth.LoginRequest;
import com.sistema.en.gestion.dto.auth.RegistroRequest;
import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.repository.AgricultorRepository;
import com.sistema.en.gestion.service.security.JwtService;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final AgricultorRepository agricultorRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            AgricultorRepository agricultorRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.agricultorRepository = agricultorRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse registrar(RegistroRequest request) {

        if (agricultorRepository.findByCorreo(request.correo()).isPresent()
                || agricultorRepository.existsByIdentificacion(
                        request.identificacion())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo o la identificación ya están registrados");
        }

        Agricultor agricultor = new Agricultor();
        agricultor.setNombres(request.nombres());
        agricultor.setApellidos(request.apellidos());
        agricultor.setIdentificacion(request.identificacion());
        agricultor.setCorreo(request.correo());
        agricultor.setTelefono(request.telefono());
        agricultor.setPasswordHash(
                passwordEncoder.encode(request.password()));

        Agricultor guardado = agricultorRepository.save(agricultor);

        String token = jwtService.generateToken(guardado.getCorreo());

        return new AuthResponse(
                token,
                "Bearer",
                guardado.getCorreo(),
                guardado.getNombres(),
                guardado.getApellidos());
    }

    public AuthResponse iniciarSesion(LoginRequest request) {

        Agricultor agricultor = agricultorRepository
                .findByCorreo(request.correo())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Credenciales inválidas"));

        if (agricultor.getPasswordHash() == null
                || !passwordEncoder.matches(
                        request.password(),
                        agricultor.getPasswordHash())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales inválidas");
        }

        String token = jwtService.generateToken(agricultor.getCorreo());

        return new AuthResponse(
                token,
                "Bearer",
                agricultor.getCorreo(),
                agricultor.getNombres(),
                agricultor.getApellidos());
    }
}
