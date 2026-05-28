package com.example.voltguard.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.example.voltguard.enums.StatusPedido;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendedor_id", nullable = false)
    private Usuario vendedor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPedido status;

    @Column(name = "justificativa_rejeicao", length = 1000)
    private String justificativaRejeicao;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> itens = new ArrayList<>();

    protected Pedido() {
    }

    public Pedido(int id, Usuario vendedor) {
        this(vendedor);
        if (id > 0) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("Id não pode ser vazio");
        }
    }

    public Pedido(Usuario vendedor) {
        validarVendedor(vendedor);
        this.vendedor = vendedor;
        this.status = StatusPedido.PENDENTE;
        this.justificativaRejeicao = null;
        this.dataCriacao = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.status == null) {
            this.status = StatusPedido.PENDENTE;
        }
        if (this.dataCriacao == null) {
            this.dataCriacao = LocalDateTime.now();
        }
    }

    public Integer getId() {
        return id;
    }

    public Usuario getVendedor() {
        return vendedor;
    }

    public void setVendedor(Usuario vendedor) {
        validarVendedor(vendedor);
        this.vendedor = vendedor;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public String getJustificativaRejeicao() {
        return justificativaRejeicao;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens.clear();
        if (itens == null) {
            return;
        }
        for (ItemPedido item : itens) {
            adicionarItem(item);
        }
    }

    public void adicionarItem(ItemPedido itemPedido) {
        if (itemPedido == null) {
            throw new IllegalArgumentException("Item não pode ser vazio");
        }
        itemPedido.setPedido(this);
        this.itens.add(itemPedido);
    }

    public void removerItem(ItemPedido itemPedido) {
        if (itemPedido != null) {
            this.itens.remove(itemPedido);
            itemPedido.setPedido(null);
        }
    }

    public void aprovar() {
        if (status == StatusPedido.PENDENTE) {
            this.status = StatusPedido.APROVADO;
            this.justificativaRejeicao = null;
        } else if (status == StatusPedido.APROVADO) {
            throw new IllegalArgumentException("Pedido ja aprovado");
        } else {
            throw new IllegalArgumentException("Pedido rejeitado");
        }
    }

    public void reprovar(String justificativaRejeicao) {
        if (status == StatusPedido.PENDENTE) {
            if (justificativaRejeicao == null || justificativaRejeicao.isBlank()) {
                throw new IllegalArgumentException("Sua justificativa nÃƒÂ£o pode ser vazio");
            }
            this.justificativaRejeicao = justificativaRejeicao;
            this.status = StatusPedido.REJEITADO;
        } else if (status == StatusPedido.APROVADO) {
            throw new IllegalArgumentException("Pedido ja aprovado");
        } else {
            throw new IllegalArgumentException("Pedido rejeitado");
        }
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", vendedor=" + (vendedor != null ? vendedor.getNome() : null) +
                ", status=" + status +
                ", dataCriacao=" + dataCriacao +
                '}';
    }

    private void validarVendedor(Usuario vendedor) {
        if (vendedor == null) {
            throw new IllegalArgumentException("Vendedor nÃƒÂ£o pode ser vazio");
        }
    }
}
