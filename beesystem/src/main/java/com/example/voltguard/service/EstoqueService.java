package com.example.voltguard.service;

import com.example.voltguard.dto.FifoSuggestionResponseDto;
import com.example.voltguard.dto.LoteFifoResponseDto;
import com.example.voltguard.enums.PerfilUsuario;
import com.example.voltguard.enums.TipoAcaoAuditoria;
import com.example.voltguard.model.Material;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.repository.MaterialRepository;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EstoqueService {

    private static final PerfilUsuario PERFIL_VENDEDOR = PerfilUsuario.VENDEDOR;
    private static final PerfilUsuario PERFIL_OFICIAL_REGISTOS = PerfilUsuario.OFICIAL_REGISTOS;

    private final MaterialRepository materialRepository;
    private final AuditoriaService auditoriaService;

    public EstoqueService(MaterialRepository materialRepository, AuditoriaService auditoriaService) {
        this.materialRepository = materialRepository;
        this.auditoriaService = auditoriaService;
    }

    public void validarSaidaMaterial(Material material) {
        if (material == null) {
            throw new IllegalArgumentException("Material nao pode ser vazio");
        }

        if (material.estaVencido()) {
            throw new IllegalArgumentException("Material estar vencido");
        }
    }

    @Transactional
    public FifoSuggestionResponseDto sugerirFifo(Usuario usuario) {
        verificarAcessoFIFO(usuario);

        List<LoteFifoResponseDto> lotesOrdenados = materialRepository.findAllByOrderByDataValidadeAscNomeAsc().stream()
                .map(this::toLoteFifoResponseDto)
                .toList();

        auditoriaService.registrarAuditoria(usuario, TipoAcaoAuditoria.CONSULTA_LOCALIZACAO_LOTE);

        return new FifoSuggestionResponseDto(
                lotesOrdenados.isEmpty() ? null : lotesOrdenados.get(0),
                lotesOrdenados);
    }

    private void verificarAcessoFIFO(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario vazio");
        }
        if (usuario.getPerfil() != PERFIL_VENDEDOR && usuario.getPerfil() != PERFIL_OFICIAL_REGISTOS) {
            throw new IllegalArgumentException("Acesso negado. Apenas vendedor ou oficial de registros podem acessar essa funcao");
        }
    }

    private LoteFifoResponseDto toLoteFifoResponseDto(Material material) {
        LocalDate dataValidade = material.getDataValidade();
        long diasRestantes = ChronoUnit.DAYS.between(LocalDate.now(), dataValidade);
        return new LoteFifoResponseDto(
                material.getId(),
                material.getNome(),
                material.getFornecedor(),
                dataValidade,
                material.estaVencido(),
                diasRestantes);
    }
}
