package com.melissa.financiamento.repository;

import com.melissa.financiamento.model.Financiamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinanciamentoRepository extends JpaRepository<Financiamento, Long> {
}
