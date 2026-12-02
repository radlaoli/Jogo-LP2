package com.LP2.Aventura_Solo.service;

 import java.util.List;

import org.springframework.stereotype.Service;

import com.LP2.Aventura_Solo.exception.ItemNaoEncontradoException;
import com.LP2.Aventura_Solo.exception.MissaoIndisponivelException;
import com.LP2.Aventura_Solo.model.item.Item;
import com.LP2.Aventura_Solo.model.missao.Missao;
import com.LP2.Aventura_Solo.model.personagem.Aventureiro;
import com.LP2.Aventura_Solo.model.personagem.Guerreiro;
import com.LP2.Aventura_Solo.model.personagem.Mago;


@Service
public class AventureiroService {

    private Aventureiro aventureiro = new Guerreiro("Kael", Aventureiro.ENERGIA_MAXIMA);

    public Aventureiro buscarAventureiro() {
        return aventureiro;
    }

    public Aventureiro criar(String nome, Aventureiro.Classe classe) {
        if (classe == Aventureiro.Classe.MAGO) {
            this.aventureiro = new Mago(nome, Aventureiro.ENERGIA_MAXIMA);
        } else {
            this.aventureiro = new Guerreiro(nome, Aventureiro.ENERGIA_MAXIMA);
        }
        return aventureiro;
    }

    public Aventureiro sofrerDano(int dano) {
        aventureiro.sofrerDano(dano);
        return aventureiro;
    }

    public Aventureiro descansar(int quantidade) {
        aventureiro.recuperarEnergia(quantidade);
        return aventureiro;
    }

    public Aventureiro aceitarMissao(Missao missao) throws MissaoIndisponivelException {
        aventureiro.aceitarMissao(missao);
        return aventureiro;
    }

    public Aventureiro concluirMissaoAtiva() throws MissaoIndisponivelException {
        aventureiro.concluirMissaoAtiva();
        return aventureiro;
    }

    public Aventureiro usarItem(String nomeItem) throws ItemNaoEncontradoException {
        aventureiro.usarItem(nomeItem);
        return aventureiro;
    }

    public List<Item> listarItensInventario() {
        return aventureiro.getInventario().getItens();
    }

    public List<Item> filtrarItensPorRaridade(Item.Raridade raridade) {
        return aventureiro.getInventario().filtrarPorRaridade(raridade);
    }

    public int calcularValorTotalInventario() {
        return aventureiro.getInventario().calcularValorTotal();
    }
}
