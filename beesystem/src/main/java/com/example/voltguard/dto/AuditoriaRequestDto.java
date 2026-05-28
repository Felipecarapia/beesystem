package com.example.voltguard.dto;

import com.example.voltguard.enums.TipoAcaoAuditoria;
import jakarta.validation.constraints.NotNull;

public record AuditoriaRequestDto(
        @NotNull Integer usuarioId,
        @NotNull TipoAcaoAuditoria acao) {
}
