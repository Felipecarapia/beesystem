package com.example.voltguard.controller;

import com.example.voltguard.dto.AuditoriaRequestDto;
import com.example.voltguard.dto.AuditoriaResponseDto;
import com.example.voltguard.dto.UsuarioResponseDto;
import com.example.voltguard.model.RegistroAuditoria;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.service.AuditoriaService;
import com.example.voltguard.service.GerenteService;
import com.example.voltguard.service.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auditorias")
public class AuditoriaController {

    private final AuditoriaService auditoriaService;
    private final GerenteService gerenteService;
    private final UsuarioService usuarioService;

    public AuditoriaController(AuditoriaService auditoriaService, GerenteService gerenteService, UsuarioService usuarioService) {
        this.auditoriaService = auditoriaService;
        this.gerenteService = gerenteService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/gerente/{gerenteId}")
    public ResponseEntity<List<AuditoriaResponseDto>> listar(@PathVariable("gerenteId") Integer gerenteId) {
        Usuario gerente = usuarioService.buscarPorId(gerenteId);
        gerenteService.verificarGerente(gerente);
        return ResponseEntity.ok(
                auditoriaService.listarAuditorias(gerente).stream()
                        .map(this::toResponseDto)
                        .toList());
    }

    @PostMapping
    public ResponseEntity<AuditoriaResponseDto> registrar(@Valid @RequestBody AuditoriaRequestDto request) {
        Usuario usuario = usuarioService.buscarPorId(request.usuarioId());
        RegistroAuditoria registro = auditoriaService.registrarAuditoria(usuario, request.acao());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDto(registro));
    }

    private AuditoriaResponseDto toResponseDto(RegistroAuditoria auditoria) {
        Usuario usuario = auditoria.getUsuario();
        return new AuditoriaResponseDto(
                auditoria.getId(),
                new UsuarioResponseDto(
                        usuario.getId(),
                        usuario.getNome(),
                        usuario.getCpf(),
                        usuario.getEmail(),
                        usuario.getPerfil(),
                        usuario.isAtivo()),
                auditoria.getAcao(),
                auditoria.getDataHora(),
                auditoria.getDescricao());
    }
}
