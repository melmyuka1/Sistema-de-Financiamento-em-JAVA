package com.melissa.financiamento.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Financiamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Informe uma descrição para o financiamento.")
    private String descricao;

    @Positive(message = "O valor do imóvel deve ser maior que zero.")
    private double valorImovel;

    @Positive(message = "O valor do financiamento deve ser maior que zero.")
    private double valorFinanciamento;

    public Financiamento() {
    }

    public Financiamento(String descricao, double valorImovel, double valorFinanciamento) {
        this.descricao = descricao;
        this.valorImovel = valorImovel;
        this.valorFinanciamento = valorFinanciamento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValorImovel() {
        return valorImovel;
    }

    public void setValorImovel(double valorImovel) {
        this.valorImovel = valorImovel;
    }

    public double getValorFinanciamento() {
        return valorFinanciamento;
    }

    public void setValorFinanciamento(double valorFinanciamento) {
        this.valorFinanciamento = valorFinanciamento;
    }
}
