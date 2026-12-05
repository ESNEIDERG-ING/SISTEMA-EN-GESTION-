package com.sistema.en.gestion.dto.auth;

public record AuthResponse(
        String token,
        String tipo,
        String correo,
        String nombres,
        String apellidos
) {
}
