package com.LP2.Aventura_Solo.model.decisao;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

import com.LP2.Aventura_Solo.exception.AventuraFinalizadaException;

public final class ArvoreDecisao {

    @Getter
    private final NoDecisao raiz;
    @Getter
    private NoDecisao atual;
    private final List<String> caminho = new ArrayList<>();

    public ArvoreDecisao(NoDecisao raiz) {
        if (raiz == null) {
            throw new IllegalArgumentException("A árvore precisa ter uma raiz.");
        }
        this.raiz = raiz;
        this.atual = raiz;
    }

    public NoDecisao escolherEsquerda() throws AventuraFinalizadaException {
        exigirEscolhaDisponivel();
        return avancar(atual.getOpcaoEsquerda(), atual.getEsquerda());
    }

    public NoDecisao escolherDireita() throws AventuraFinalizadaException {
        exigirEscolhaDisponivel();
        return avancar(atual.getOpcaoDireita(), atual.getDireita());
    }

    public NoDecisao reiniciar() {
        atual = raiz;
        caminho.clear();
        return atual;
    }

    public List<String> getCaminho() {
        return List.copyOf(caminho);
    }

    public int calcularAltura() {
        return calcularAltura(raiz);
    }

    public int contarNos() {
        return contarNos(raiz);
    }

    public int contarFinais() {
        return contarFinais(raiz);
    }

    private int calcularAltura(NoDecisao no) {
        if (no == null) {
            return 0;
        }
        return 1 + Math.max(calcularAltura(no.getEsquerda()), calcularAltura(no.getDireita()));
    }

    private int contarNos(NoDecisao no) {
        if (no == null) {
            return 0;
        }
        return 1 + contarNos(no.getEsquerda()) + contarNos(no.getDireita());
    }

    private int contarFinais(NoDecisao no) {
        if (no == null) {
            return 0;
        }
        if (no.ehFinal()) {
            return 1;
        }
        return contarFinais(no.getEsquerda()) + contarFinais(no.getDireita());
    }

    private NoDecisao avancar(String opcaoEscolhida, NoDecisao proximo) {
        caminho.add(opcaoEscolhida);
        atual = proximo;
        return atual;
    }

    private void exigirEscolhaDisponivel() throws AventuraFinalizadaException {
        if (atual.ehFinal()) {
            throw new AventuraFinalizadaException("A aventura já chegou a um final. Reinicie para jogar de novo.");
        }
    }
}
