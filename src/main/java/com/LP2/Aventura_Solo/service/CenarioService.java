package com.LP2.Aventura_Solo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.LP2.Aventura_Solo.exception.CenarioIndisponivelException;
import com.LP2.Aventura_Solo.exception.PersonagemInexistenteException;
import com.LP2.Aventura_Solo.model.cenario.Cenario;
import com.LP2.Aventura_Solo.model.item.Arma;
import com.LP2.Aventura_Solo.model.item.Equipamento;
import com.LP2.Aventura_Solo.model.item.Item;
import com.LP2.Aventura_Solo.model.item.Pocao;
import com.LP2.Aventura_Solo.model.personagem.Chefe;
import com.LP2.Aventura_Solo.model.personagem.Inimigo;


@Service
public class CenarioService {

    private final List<Cenario> cenarios = new ArrayList<>();
    private int indiceAtual = 0;

    public CenarioService() {
        montarCenarios();
    }

    public Cenario buscarCenarioAtual() {
        return cenarios.get(indiceAtual);
    }

    public List<Cenario> listar() {
        return List.copyOf(cenarios);
    }

    public List<Inimigo> listarInimigosVivos() {
        return buscarCenarioAtual().listarInimigosVivos();
    }

    public Inimigo buscarInimigo(String nome) throws PersonagemInexistenteException {
        return buscarCenarioAtual().buscarInimigo(nome);
    }

    public Cenario avancar() throws CenarioIndisponivelException {
        Cenario atual = buscarCenarioAtual();
        if (!atual.estaLimpo()) {
            throw new CenarioIndisponivelException("Derrote todos os inimigos de \"" + atual.getNome() + "\" antes de avançar.");
        }
        if (indiceAtual >= cenarios.size() - 1) {
            throw new CenarioIndisponivelException("Não há mais cenários. A aventura chegou ao fim.");
        }
        indiceAtual++;
        return buscarCenarioAtual();
    }

    public Cenario reiniciar() {
        montarCenarios();
        return buscarCenarioAtual();
    }

    private void montarCenarios() {
        cenarios.clear();
        indiceAtual = 0;

        cenarios.add(new Cenario(
                "Floresta Sombria",
                "Árvores antigas escondem criaturas famintas à espreita.",
                List.of(
                        new Inimigo("Goblin Batedor", 40, 8,
                                new Arma("Adaga Enferrujada", Item.Raridade.COMUM, 10, 4)),
                        new Inimigo("Lobo Sombrio", 50, 10,
                                new Equipamento("Pele de Lobo", Item.Raridade.COMUM, 15, 2))
                )
        ));

        cenarios.add(new Cenario(
                "Caverna dos Ecos",
                "Um labirinto de pedra onde cada passo ressoa nas paredes.",
                List.of(
                        new Inimigo("Morcego Gigante", 45, 9,
                                new Pocao("Poção de Cura", Item.Raridade.COMUM, 20, 40)),
                        new Inimigo("Esqueleto Guardião", 70, 12,
                                new Arma("Espada de Ferro", Item.Raridade.RARO, 40, 8))
                )
        ));

        cenarios.add(new Cenario(
                "Castelo do Lorde Negro",
                "A fortaleza em ruínas onde o Lorde Negro espera por qualquer desafiante.",
                List.of(
                        new Inimigo("Cavaleiro Maldito", 90, 15,
                                new Equipamento("Armadura Negra", Item.Raridade.EPICO, 120, 3)),
                        new Chefe("Lorde Negro", 150, 18,
                                new Arma("Espada Sombria", Item.Raridade.LENDARIO, 500, 20))
                )
        ));
    }
}
