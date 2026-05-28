package com.example.voltguard.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.voltguard.exception.ResourceNotFoundException;
import com.example.voltguard.model.Material;
import com.example.voltguard.repository.MaterialRepository;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;

    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    @Transactional(readOnly = true)
    public List<Material> listarTodos() {
        return materialRepository.findAllByOrderByNomeAsc();
    }

    @Transactional(readOnly = true)
    public Material buscarPorId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id não pode ser vazio");
        }
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Material não encontrado"));
    }

    @Transactional
    public Material salvar(Material material) {
        if (material == null) {
            throw new IllegalArgumentException("Material não pode ser vazio");
        }
        return materialRepository.save(material);
    }
}
