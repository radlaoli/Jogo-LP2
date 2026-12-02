package com.LP2.Aventura_Solo.controller;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.LP2.Aventura_Solo.dto.ArvoreResponse;
import com.LP2.Aventura_Solo.dto.DecisaoResponse;
import com.LP2.Aventura_Solo.service.DecisaoService;

@RestController
@RequestMapping("/decisao")
@RequiredArgsConstructor
public class DecisaoController {

    private final DecisaoService decisaoService;

    @GetMapping
    public DecisaoResponse buscarAtual() {
        return DecisaoResponse.from(decisaoService.buscarArvore());
    }

    @PostMapping("/esquerda")
    public DecisaoResponse escolherEsquerda() throws Exception {
        return DecisaoResponse.from(decisaoService.escolherEsquerda());
    }

    @PostMapping("/direita")
    public DecisaoResponse escolherDireita() throws Exception {
        return DecisaoResponse.from(decisaoService.escolherDireita());
    }

    @PostMapping("/reiniciar")
    public DecisaoResponse reiniciar() {
        return DecisaoResponse.from(decisaoService.reiniciar());
    }

    @GetMapping("/arvore")
    public ArvoreResponse buscarEstatisticasArvore() {
        return ArvoreResponse.from(decisaoService.buscarArvore());
    }
}
