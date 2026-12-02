package com.LP2.Aventura_Solo.model.cenario;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

import com.LP2.Aventura_Solo.exception.PersonagemInexistenteException;
import com.LP2.Aventura_Solo.model.personagem.Inimigo;

@Getter
public final class Cenario {

    private final String nome;
    private final String descricao;
    private final List<Inimigo> inimigos;

    public Cenario(String nome, String descricao, List<Inimigo> inimigos) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do cenário não pode ser vazio.");
        }
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição do cenário não pode ser vazia.");
        }
        if (inimigos == null || inimigos.isEmpty()) {
            throw new IllegalArgumentException("O cenário precisa ter pelo menos um inimigo.");
        }
        this.nome = nome;
        this.descricao = descricao;
        this.inimigos = new ArrayList<>(inimigos);
    }

    public List<Inimigo> listarInimigosVivos() {
        return inimigos.stream()
                .filter(Inimigo::estaVivo)
                .toList();
    }

    public Inimigo buscarInimigo(String nomeInimigo) throws PersonagemInexistenteException {
        return inimigos.stream()
                .filter(inimigo -> inimigo.estaVivo() && inimigo.getNome().equalsIgnoreCase(nomeInimigo))
                .findFirst()
                .orElseThrow(() -> new PersonagemInexistenteException(
                        "Inimigo \"" + nomeInimigo + "\" não encontrado no cenário " + nome + "."));
    }

    public boolean estaLimpo() {
        return inimigos.stream().noneMatch(Inimigo::estaVivo);
    }
}
