package com.LP2.Aventura_Solo.model.decisao;

import lombok.Getter;

@Getter
public final class NoDecisao {

    private final String situacao;
    private final String opcaoEsquerda;
    private final String opcaoDireita;
    private final NoDecisao esquerda;
    private final NoDecisao direita;

    public NoDecisao(String situacao, String opcaoEsquerda, NoDecisao esquerda, String opcaoDireita, NoDecisao direita) {
        if (situacao == null || situacao.isBlank()) {
            throw new IllegalArgumentException("A situação do nó não pode ser vazia.");
        }
        if (opcaoEsquerda == null || opcaoEsquerda.isBlank() || opcaoDireita == null || opcaoDireita.isBlank()) {
            throw new IllegalArgumentException("Um nó de escolha precisa ter as duas opções.");
        }
        if (esquerda == null || direita == null) {
            throw new IllegalArgumentException("Um nó de escolha precisa ter os dois filhos.");
        }
        this.situacao = situacao;
        this.opcaoEsquerda = opcaoEsquerda;
        this.esquerda = esquerda;
        this.opcaoDireita = opcaoDireita;
        this.direita = direita;
    }

    public NoDecisao(String situacao) {
        if (situacao == null || situacao.isBlank()) {
            throw new IllegalArgumentException("A situação do nó não pode ser vazia.");
        }
        this.situacao = situacao;
        this.opcaoEsquerda = null;
        this.esquerda = null;
        this.opcaoDireita = null;
        this.direita = null;
    }

    public boolean ehFinal() {
        return esquerda == null && direita == null;
    }
}
