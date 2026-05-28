package com.example.voltguard.dto;

import com.example.voltguard.enums.PerfilUsuario;

public record UsuarioResponseDto(
        Integer id,
        String nome,
        String cpf,
        String email,
        PerfilUsuario perfil,
        boolean ativo) {
}
