package com.example.voltguard.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.voltguard.enums.TipoAcaoAuditoria;
import com.example.voltguard.model.RegistroAuditoria;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.repository.RegistroAuditoriaRepository;

@Service
public class AuditoriaService {

    private final RegistroAuditoriaRepository registroAuditoriaRepository;

    public AuditoriaService(RegistroAuditoriaRepository registroAuditoriaRepository) {
        this.registroAuditoriaRepository = registroAuditoriaRepository;
    }

    @Transactional
    public RegistroAuditoria registrarAuditoria(Usuario usuario, TipoAcaoAuditoria acao) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário vazio");
        }
        if (acao == null) {
            throw new IllegalArgumentException("Ação vazia");
        }

        RegistroAuditoria registrarAuditoria = new RegistroAuditoria(usuario, acao);
        return registroAuditoriaRepository.save(registrarAuditoria);
    }

    @Transactional(readOnly = true)
    public List<RegistroAuditoria> listarAuditorias(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário vazio");
        }
        return registroAuditoriaRepository.findAllByOrderByDataHoraDesc();
    }
}
