package com.example.voltguard.controller;

import com.example.voltguard.dto.MaterialRequestDto;
import com.example.voltguard.dto.MaterialResponseDto;
import com.example.voltguard.dto.FifoSuggestionResponseDto;
import com.example.voltguard.model.Material;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.service.EstoqueService;
import com.example.voltguard.service.MaterialService;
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
@RequestMapping("/api/estoque")
public class EstoqueController {

    private final MaterialService materialService;
    private final EstoqueService estoqueService;
    private final UsuarioService usuarioService;

    public EstoqueController(MaterialService materialService, EstoqueService estoqueService, UsuarioService usuarioService) {
        this.materialService = materialService;
        this.estoqueService = estoqueService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/materiais")
    public ResponseEntity<MaterialResponseDto> cadastrar(@Valid @RequestBody MaterialRequestDto request) {
        Material material = new Material(request.nome(), request.dataValidade(), request.fornecedor());
        Material salvo = materialService.salvar(material);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDto(salvo));
    }

    @GetMapping("/materiais")
    public ResponseEntity<List<MaterialResponseDto>> listar() {
        return ResponseEntity.ok(
                materialService.listarTodos().stream()
                        .map(this::toResponseDto)
                        .toList());
    }

    @GetMapping("/materiais/{materialId}")
    public ResponseEntity<MaterialResponseDto> buscarPorId(@PathVariable("materialId") Integer materialId) {
        return ResponseEntity.ok(toResponseDto(materialService.buscarPorId(materialId)));
    }

    @PostMapping("/materiais/{materialId}/validar-saida")
    public ResponseEntity<Void> validarSaida(@PathVariable("materialId") Integer materialId) {
        Material material = materialService.buscarPorId(materialId);
        estoqueService.validarSaidaMaterial(material);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/fifo/{usuarioId}")
    public ResponseEntity<FifoSuggestionResponseDto> fifo(@PathVariable("usuarioId") Integer usuarioId) {
        Usuario usuario = usuarioService.buscarPorId(usuarioId);
        return ResponseEntity.ok(estoqueService.sugerirFifo(usuario));
    }

    private MaterialResponseDto toResponseDto(Material material) {
        return new MaterialResponseDto(
                material.getId(),
                material.getNome(),
                material.getFornecedor(),
                material.getDataValidade(),
                material.estaVencido());
    }
}
