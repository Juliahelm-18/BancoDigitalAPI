package com.bancodigitalapi.config;

import com.bancodigitalapi.model.ContaBancaria;
import com.bancodigitalapi.repository.ContaBancariaRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner carregarDados(ContaBancariaRepository repository) {

        return args -> {

            repository.save(
                    new ContaBancaria(
                            "1001",
                            "Julia Ferreira",
                            true));

            repository.save(
                    new ContaBancaria(
                            "1002",
                            "Maria Silva",
                            true));
        };
    }
}