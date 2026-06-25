package com.bancodigitalapi.controller;

import com.bancodigitalapi.model.ContaBancaria;
import com.bancodigitalapi.service.ContaBancariaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/contas")
public class ContaBancariaController {

    private final ContaBancariaService service;

    public ContaBancariaController(ContaBancariaService service) {
        this.service = service;
    }

    @PostMapping
    public ContaBancaria criarConta(@RequestBody ContaBancaria conta) {
        return service.criarConta(conta);
    }

    @GetMapping
    public List<ContaBancaria> buscarTodasContas() {
        return service.buscarTodasContas();
    }

    @GetMapping("/{id}")
    public ContaBancaria buscarContaPorId(@PathVariable Long id) {
        return service.buscarContaPorId(id);
    }

    @PutMapping("/{id}/depositar")
    public ContaBancaria depositar(
            @PathVariable Long id,
            @RequestBody Map<String, Double> payload) {

        return service.depositar(id, payload.get("valor"));
    }

    @PutMapping("/{id}/sacar")
    public ContaBancaria sacar(
            @PathVariable Long id,
            @RequestBody Map<String, Double> payload) {

        return service.sacar(id, payload.get("valor"));
    }

    @PutMapping("/{id}/status")
    public ContaBancaria alterarStatus(
            @PathVariable Long id,
            @RequestParam boolean ativa) {

        return service.ativarDesativarConta(id, ativa);
    }
}