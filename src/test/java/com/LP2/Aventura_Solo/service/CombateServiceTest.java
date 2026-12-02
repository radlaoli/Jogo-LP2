package com.LP2.Aventura_Solo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.LP2.Aventura_Solo.exception.PersonagemInexistenteException;
import com.LP2.Aventura_Solo.model.combate.ResultadoCombate;
import com.LP2.Aventura_Solo.model.item.Arma;
import com.LP2.Aventura_Solo.model.item.Item;
import com.LP2.Aventura_Solo.model.personagem.Guerreiro;
import com.LP2.Aventura_Solo.model.personagem.Inimigo;

@ExtendWith(MockitoExtension.class)
class CombateServiceTest {

    @Mock
    AventureiroService aventureiroService;

    @Mock
    CenarioService cenarioService;

    @InjectMocks
    CombateService combateService;

    @Test
    void deveDerrotarInimigoEGuardarEspolioQuandoAtaqueZeraEnergia() throws Exception {
        Guerreiro guerreiro = new Guerreiro("Kael", 100);
        Arma adaga = new Arma("Adaga Enferrujada", Item.Raridade.COMUM, 10, 4);
        Inimigo goblin = new Inimigo("Goblin Batedor", 10, 8, adaga);
        when(aventureiroService.buscarAventureiro()).thenReturn(guerreiro);
        when(cenarioService.buscarInimigo("Goblin Batedor")).thenReturn(goblin);

        ResultadoCombate resultado = combateService.atacar("Goblin Batedor");

        assertTrue(resultado.isAlvoDerrotado());
        assertSame(adaga, resultado.getEspolio());
        assertEquals(0, resultado.getDanoRecebido());
        assertTrue(guerreiro.getInventario().getItens().contains(adaga));
        verify(cenarioService).buscarInimigo("Goblin Batedor");
    }

    @Test
    void deveReceberContraAtaqueQuandoInimigoSobrevive() throws Exception {
        Guerreiro guerreiro = new Guerreiro("Kael", 100);
        Inimigo lobo = new Inimigo("Lobo Sombrio", 50, 10, null);
        when(aventureiroService.buscarAventureiro()).thenReturn(guerreiro);
        when(cenarioService.buscarInimigo("Lobo Sombrio")).thenReturn(lobo);

        ResultadoCombate resultado = combateService.atacar("Lobo Sombrio");

        assertFalse(resultado.isAlvoDerrotado());
        assertEquals(12, resultado.getDanoCausado());
        assertEquals(10, resultado.getDanoRecebido());
        assertEquals(90, resultado.getEnergiaAtacante());
    }

    @Test
    void deveLancarExcecaoQuandoInimigoNaoExisteNoCenario() throws Exception {
        when(cenarioService.buscarInimigo("Dragão"))
                .thenThrow(new PersonagemInexistenteException("Inimigo \"Dragão\" não encontrado."));

        assertThrows(PersonagemInexistenteException.class, () -> combateService.atacar("Dragão"));

        verify(aventureiroService).buscarAventureiro();
        verify(cenarioService).buscarInimigo("Dragão");
    }
}
