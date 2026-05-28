package com.example.voltguard.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "materiais")
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column
    private String fornecedor;

    @Column(name = "data_validade", nullable = false)
    private LocalDate dataValidade;

    protected Material() {
    }

    public Material(String nome, LocalDate dataValidade) {
        this(nome, dataValidade, null);
    }

    public Material(String nome, LocalDate dataValidade, String fornecedor) {
        validarNome(nome);
        validarDataValidade(dataValidade);
        this.nome = nome;
        this.fornecedor = normalizarFornecedor(fornecedor);
        this.dataValidade = dataValidade;
    }

    @PrePersist
    public void prePersist() {
        validarNome(this.nome);
        validarDataValidade(this.dataValidade);
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = normalizarFornecedor(fornecedor);
    }

    public LocalDate getDataValiDate() {
        return dataValidade;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        validarDataValidade(dataValidade);
        this.dataValidade = dataValidade;
    }

    public boolean estaVencido() {
        return dataValidade.isBefore(LocalDate.now());
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio");
        }
    }

    private void validarDataValidade(LocalDate dataValidade) {
        if (dataValidade == null) {
            throw new IllegalArgumentException("Insira a validade do produto ");
        }
        if (dataValidade.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Produto vencido");
        }
    }

    private String normalizarFornecedor(String fornecedor) {
        if (fornecedor == null || fornecedor.isBlank()) {
            return null;
        }
        return fornecedor.trim();
    }
}
