package com.LP2.Aventura_Solo.dto;

import java.util.List;

import com.LP2.Aventura_Solo.model.decisao.ArvoreDecisao;
import com.LP2.Aventura_Solo.model.decisao.NoDecisao;

public record DecisaoResponse(
        String situacao,
        String opcaoEsquerda,
        String opcaoDireita,
        boolean fim,
        List<String> caminho
) {
    public static DecisaoResponse from(ArvoreDecisao arvore) {
        NoDecisao atual = arvore.getAtual();
        return new DecisaoResponse(
                atual.getSituacao(),
                atual.getOpcaoEsquerda(),
                atual.getOpcaoDireita(),
                atual.ehFinal(),
                arvore.getCaminho());
    }
}
