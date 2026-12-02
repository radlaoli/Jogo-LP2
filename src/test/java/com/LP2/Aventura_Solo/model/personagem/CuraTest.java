package com.LP2.Aventura_Solo.model.personagem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.LP2.Aventura_Solo.exception.ItemNaoEncontradoException;
import com.LP2.Aventura_Solo.model.item.Item;
import com.LP2.Aventura_Solo.model.item.Pocao;

class CuraTest {

    @Test
    void deveRecuperarEnergiaQuandoUsaPocao() throws Exception {
        Guerreiro guerreiro = new Guerreiro("Kael", 50);
        guerreiro.getInventario().adicionar(new Pocao("Poção de Cura", Item.Raridade.COMUM, 20, 30));

        guerreiro.usarItem("Poção de Cura");

        assertEquals(80, guerreiro.getEnergia());
    }

    @Test
    void deveRemoverPocaoDoInventarioQuandoEUsada() throws Exception {
        Guerreiro guerreiro = new Guerreiro("Kael", 50);
        guerreiro.getInventario().adicionar(new Pocao("Poção de Cura", Item.Raridade.COMUM, 20, 30));

        guerreiro.usarItem("Poção de Cura");

        assertEquals(0, guerreiro.getInventario().getQuantidadeAtual());
    }

    @Test
    void deveLimitarEnergiaAoMaximoQuandoCuraUltrapassaLimite() throws Exception {
        Guerreiro guerreiro = new Guerreiro("Kael", 90);
        guerreiro.getInventario().adicionar(new Pocao("Poção de Cura", Item.Raridade.COMUM, 20, 40));

        guerreiro.usarItem("Poção de Cura");

        assertEquals(Aventureiro.ENERGIA_MAXIMA, guerreiro.getEnergia());
    }

    @Test
    void deveLancarExcecaoQuandoItemNaoExisteNoInventario() {
        Guerreiro guerreiro = new Guerreiro("Kael", 50);

        ItemNaoEncontradoException erro = assertThrows(
                ItemNaoEncontradoException.class,
                () -> guerreiro.usarItem("Elixir Lendário"));

        assertEquals("Item \"Elixir Lendário\" não encontrado no inventário.", erro.getMessage());
        assertEquals(50, guerreiro.getEnergia());
    }
}
