package com.LP2.Aventura_Solo.model.personagem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;
import com.LP2.Aventura_Solo.model.item.Arma;
import com.LP2.Aventura_Solo.model.item.Equipamento;
import com.LP2.Aventura_Solo.model.item.Item;

class AtaqueTest {

    @Test
    void deveCausarDanoDaForcaBaseQuandoGuerreiroAtacaSemArma() throws Exception {
        Guerreiro guerreiro = new Guerreiro("Kael", 100);
        Inimigo goblin = new Inimigo("Goblin Batedor", 40, 8, null);

        guerreiro.atacar(goblin);

        assertEquals(28, goblin.getEnergia());
    }

    @Test
    void deveSomarDanoDaMelhorArmaQuandoGuerreiroTemArmas() throws Exception {
        Guerreiro guerreiro = new Guerreiro("Kael", 100);
        guerreiro.getInventario().adicionar(new Arma("Adaga Enferrujada", Item.Raridade.COMUM, 10, 4));
        guerreiro.getInventario().adicionar(new Arma("Espada de Ferro", Item.Raridade.RARO, 40, 8));
        Inimigo lobo = new Inimigo("Lobo Sombrio", 50, 10, null);

        guerreiro.atacar(lobo);

        assertEquals(30, lobo.getEnergia());
    }

    @Test
    void deveCausarDanoMagicoEGastarEnergiaQuandoMagoLancaFeitico() throws Exception {
        Mago mago = new Mago("Lyra", 100);
        Inimigo esqueleto = new Inimigo("Esqueleto Guardião", 70, 12, null);

        mago.atacar(esqueleto);

        assertEquals(45, esqueleto.getEnergia());
        assertEquals(92, mago.getEnergia());
    }

    @Test
    void deveLancarExcecaoQuandoMagoNaoTemEnergiaParaFeitico() {
        Mago mago = new Mago("Lyra", 8);
        Inimigo morcego = new Inimigo("Morcego Gigante", 45, 9, null);

        assertThrows(EnergiaInsuficienteException.class, () -> mago.atacar(morcego));
        assertEquals(45, morcego.getEnergia());
    }

    @Test
    void deveCausarDanoDobradoQuandoChefeDaOTerceiroAtaque() throws Exception {
        Chefe lordeNegro = new Chefe("Lorde Negro", 150, 10, null);
        Guerreiro guerreiro = new Guerreiro("Kael", 100);
        lordeNegro.atacar(guerreiro);
        lordeNegro.atacar(guerreiro);
        int energiaAntes = guerreiro.getEnergia();

        lordeNegro.atacar(guerreiro);

        assertEquals(20, energiaAntes - guerreiro.getEnergia());
    }

    @Test
    void deveReduzirDanoRecebidoQuandoAventureiroTemEquipamento() {
        Guerreiro guerreiro = new Guerreiro("Kael", 100);
        guerreiro.getInventario().adicionar(new Equipamento("Pele de Lobo", Item.Raridade.COMUM, 15, 3));

        guerreiro.sofrerDano(10);

        assertEquals(93, guerreiro.getEnergia());
    }
}
