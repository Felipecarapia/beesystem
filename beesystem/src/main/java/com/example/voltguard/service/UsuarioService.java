package com.example.voltguard.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.voltguard.exception.ResourceNotFoundException;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public Usuario buscarPorId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id não pode ser vazio");
        }
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
    }

    @Transactional
    public Usuario salvar(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não pode ser vazio");
        }
        return usuarioRepository.save(usuario);
    }
}
