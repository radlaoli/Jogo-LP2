package com.LP2.Aventura_Solo.service;

import org.springframework.stereotype.Service;


import lombok.RequiredArgsConstructor;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;
import com.LP2.Aventura_Solo.exception.PersonagemInexistenteException;
import com.LP2.Aventura_Solo.model.combate.ResultadoCombate;
import com.LP2.Aventura_Solo.model.item.Item;
import com.LP2.Aventura_Solo.model.personagem.Aventureiro;
import com.LP2.Aventura_Solo.model.personagem.Inimigo;

@Service
@RequiredArgsConstructor
public class CombateService {

    private final AventureiroService aventureiroService;
    private final CenarioService cenarioService;

    public ResultadoCombate atacar(String nomeInimigo) throws PersonagemInexistenteException, EnergiaInsuficienteException {
        Aventureiro aventureiro = aventureiroService.buscarAventureiro();
        Inimigo inimigo = cenarioService.buscarInimigo(nomeInimigo);

        int energiaInimigoAntes = inimigo.getEnergia();
        aventureiro.atacar(inimigo);
        int danoCausado = energiaInimigoAntes - inimigo.getEnergia();

        boolean derrotado = !inimigo.estaVivo();
        Item espolio = null;
        int danoRecebido = 0;

        if (derrotado) {
            Item item = inimigo.getEspolio();
            if (item != null && aventureiro.getInventario().adicionar(item)) {
                espolio = item;
            }
        } else {
            int energiaAventureiroAntes = aventureiro.getEnergia();
            inimigo.atacar(aventureiro);
            danoRecebido = energiaAventureiroAntes - aventureiro.getEnergia();
        }

        return new ResultadoCombate(
                aventureiro.getNome(),
                inimigo.getNome(),
                danoCausado,
                danoRecebido,
                aventureiro.getEnergia(),
                inimigo.getEnergia(),
                derrotado,
                espolio
        );
    }
}
