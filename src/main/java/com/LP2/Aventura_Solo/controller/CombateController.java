package com.LP2.Aventura_Solo.controller;

import org.springframework.web.bind.annotation.*;


import lombok.RequiredArgsConstructor;

import com.LP2.Aventura_Solo.model.combate.ResultadoCombate;
import com.LP2.Aventura_Solo.service.CombateService;

@RestController
@RequestMapping("/combate")
@RequiredArgsConstructor
public class CombateController {

    private final CombateService combateService;

    @PostMapping("/atacar/{nomeInimigo}")
    public ResultadoCombate atacar(@PathVariable String nomeInimigo) throws Exception {
        return combateService.atacar(nomeInimigo);
    }
}
