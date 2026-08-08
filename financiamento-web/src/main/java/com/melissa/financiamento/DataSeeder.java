package com.melissa.financiamento;

import com.melissa.financiamento.model.Financiamento;
import com.melissa.financiamento.repository.FinanciamentoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FinanciamentoRepository repository;

    public DataSeeder(FinanciamentoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Financiamento("Apartamento Centro", 200000.0, 220000.0));
            repository.save(new Financiamento("Casa Bairro Novo", 300000.0, 380000.0));
            repository.save(new Financiamento("Kitnet Universitária", 150000.0, 155000.0));
            repository.save(new Financiamento("Sobrado Jardim das Flores", 250000.0, 275000.0));
        }
    }
}
