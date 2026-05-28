package com.example.voltguard.dto;

import com.example.voltguard.enums.PerfilUsuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioCreateRequestDto(
        @NotBlank String nome,
        @NotBlank String cpf,
        @NotBlank String email,
        @NotNull PerfilUsuario perfil) {
}
