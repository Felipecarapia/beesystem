package com.example.voltguard.dto;

import com.example.voltguard.enums.PerfilUsuario;
import java.util.List;

public record DashboardResponseDto(
        PerfilUsuario perfil,
        boolean visaoCompleta,
        long totalPedidosAprovados,
        long totalItensVendidos,
        List<GiroEstoquePeriodoDto> giroEstoqueMensal,
        List<GiroEstoqueMaterialDto> giroEstoquePorMaterial,
        List<AlertaValidadeDto> alertasValidade,
        List<PerformanceFornecedorDto> performanceFornecedores) {
}
