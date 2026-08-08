package com.melissa.financiamento.service;

import com.melissa.financiamento.model.Financiamento;
import com.melissa.financiamento.repository.FinanciamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinanciamentoService {

    private final FinanciamentoRepository repository;

    public FinanciamentoService(FinanciamentoRepository repository) {
        this.repository = repository;
    }

    public List<Financiamento> listarTodos() {
        return repository.findAll();
    }

    public Financiamento buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Financiamento não encontrado: " + id));
    }

    public Financiamento salvar(Financiamento financiamento) {
        return repository.save(financiamento);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public double somarValorImoveis(List<Financiamento> financiamentos) {
        return financiamentos.stream().mapToDouble(Financiamento::getValorImovel).sum();
    }

    public double somarValorFinanciamentos(List<Financiamento> financiamentos) {
        return financiamentos.stream().mapToDouble(Financiamento::getValorFinanciamento).sum();
    }
}
