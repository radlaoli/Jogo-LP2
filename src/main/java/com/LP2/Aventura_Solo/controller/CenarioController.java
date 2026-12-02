package com.LP2.Aventura_Solo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;


import lombok.RequiredArgsConstructor;

import com.LP2.Aventura_Solo.model.cenario.Cenario;
import com.LP2.Aventura_Solo.model.personagem.Inimigo;
import com.LP2.Aventura_Solo.service.CenarioService;

@RestController
@RequestMapping("/cenario")
@RequiredArgsConstructor
public class CenarioController {

    private final CenarioService cenarioService;

    @GetMapping
    public Cenario buscarCenarioAtual() {
        return cenarioService.buscarCenarioAtual();
    }

    @GetMapping("/todos")
    public List<Cenario> listar() {
        return cenarioService.listar();
    }

    @GetMapping("/inimigos")
    public List<Inimigo> listarInimigosVivos() {
        return cenarioService.listarInimigosVivos();
    }

    @GetMapping("/inimigos/{nome}")
    public Inimigo buscarInimigo(@PathVariable String nome) throws Exception {
        return cenarioService.buscarInimigo(nome);
    }

    @PostMapping("/avancar")
    public Cenario avancar() throws Exception {
        return cenarioService.avancar();
    }

    @PostMapping("/reiniciar")
    public Cenario reiniciar() {
        return cenarioService.reiniciar();
    }
}
