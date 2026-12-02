package com.LP2.Aventura_Solo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.LP2.Aventura_Solo.exception.CenarioIndisponivelException;
import com.LP2.Aventura_Solo.model.cenario.Cenario;
import com.LP2.Aventura_Solo.model.personagem.Inimigo;

class CenarioServiceTest {

    private CenarioService cenarioService;

    @BeforeEach
    void preparar() {
        cenarioService = new CenarioService();
    }

    @Test
    void deveImpedirAvancoQuandoHaInimigosVivos() {
        CenarioIndisponivelException erro = assertThrows(
                CenarioIndisponivelException.class,
                () -> cenarioService.avancar());

        assertEquals("Derrote todos os inimigos de \"Floresta Sombria\" antes de avançar.", erro.getMessage());
        assertEquals("Floresta Sombria", cenarioService.buscarCenarioAtual().getNome());
    }

    @Test
    void deveAvancarParaProximoCenarioQuandoTodosInimigosForamDerrotados() throws Exception {
        derrotarInimigosDoCenarioAtual();

        Cenario proximo = cenarioService.avancar();

        assertEquals("Caverna dos Ecos", proximo.getNome());
    }

    @Test
    void deveImpedirAvancoQuandoEstaNoUltimoCenario() throws Exception {
        derrotarInimigosDoCenarioAtual();
        cenarioService.avancar();
        derrotarInimigosDoCenarioAtual();
        cenarioService.avancar();
        derrotarInimigosDoCenarioAtual();

        CenarioIndisponivelException erro = assertThrows(
                CenarioIndisponivelException.class,
                () -> cenarioService.avancar());

        assertEquals("Não há mais cenários. A aventura chegou ao fim.", erro.getMessage());
        assertEquals("Castelo do Lorde Negro", cenarioService.buscarCenarioAtual().getNome());
    }

    private void derrotarInimigosDoCenarioAtual() {
        for (Inimigo inimigo : cenarioService.listarInimigosVivos()) {
            inimigo.sofrerDano(inimigo.getEnergia());
        }
    }
}
