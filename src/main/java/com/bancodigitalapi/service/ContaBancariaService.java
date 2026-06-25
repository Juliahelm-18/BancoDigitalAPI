package com.bancodigitalapi.service;

import com.bancodigitalapi.model.ContaBancaria;
import com.bancodigitalapi.repository.ContaBancariaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ContaBancariaService {

    private final ContaBancariaRepository repository;

    public ContaBancariaService(ContaBancariaRepository repository) {
        this.repository = repository;
    }

    public ContaBancaria criarConta(ContaBancaria conta) {
        conta.setSaldo(0.0);
        return repository.save(conta);
    }

    public List<ContaBancaria> buscarTodasContas() {
        return repository.findAll();
    }

    public ContaBancaria buscarContaPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Conta não encontrada"));
    }

    public ContaBancaria depositar(Long id, double valor) {

        ContaBancaria conta = buscarContaPorId(id);

        conta.depositar(valor);

        return repository.save(conta);
    }

    public ContaBancaria sacar(Long id, double valor) {

        ContaBancaria conta = buscarContaPorId(id);

        conta.sacar(valor);

        return repository.save(conta);
    }

    public ContaBancaria ativarDesativarConta(Long id, boolean ativa) {

        ContaBancaria conta = buscarContaPorId(id);

        conta.setAtiva(ativa);

        return repository.save(conta);
    }
}