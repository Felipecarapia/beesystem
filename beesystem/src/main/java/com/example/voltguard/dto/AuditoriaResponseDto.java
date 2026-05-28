package com.example.voltguard.dto;

import com.example.voltguard.enums.TipoAcaoAuditoria;
import java.time.LocalDateTime;

public record AuditoriaResponseDto(
        Integer id,
        UsuarioResponseDto usuario,
        TipoAcaoAuditoria acao,
        LocalDateTime dataHora,
        String descricao) {
}
