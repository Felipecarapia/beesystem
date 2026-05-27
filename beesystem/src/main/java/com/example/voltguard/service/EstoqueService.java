package com.example.voltguard.service;

import com.example.voltguard.model.Material;

public class EstoqueService {

    public void validarSaidaMaterial (Material material){
        if (material == null){
             throw new IllegalArgumentException("Material não pode ser vazio");
        }
        
        if(material.estaVencido()){
            throw new IllegalArgumentException("Material estar vencido");
        }
    }
}
