package com.LP2.Aventura_Solo.service;

import org.springframework.stereotype.Service;

import com.LP2.Aventura_Solo.exception.AventuraFinalizadaException;
import com.LP2.Aventura_Solo.model.decisao.ArvoreDecisao;
import com.LP2.Aventura_Solo.model.decisao.HistoriaAventura;

@Service
public class DecisaoService {

    private final ArvoreDecisao arvore = new ArvoreDecisao(HistoriaAventura.montar());

    public ArvoreDecisao buscarArvore() {
        return arvore;
    }

    public ArvoreDecisao escolherEsquerda() throws AventuraFinalizadaException {
        arvore.escolherEsquerda();
        return arvore;
    }

    public ArvoreDecisao escolherDireita() throws AventuraFinalizadaException {
        arvore.escolherDireita();
        return arvore;
    }

    public ArvoreDecisao reiniciar() {
        arvore.reiniciar();
        return arvore;
    }
}
