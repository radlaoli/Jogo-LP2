package com.LP2.Aventura_Solo.dto;

import com.LP2.Aventura_Solo.model.decisao.ArvoreDecisao;

public record ArvoreResponse(
        int altura,
        int totalNos,
        int totalFinais
) {
    public static ArvoreResponse from(ArvoreDecisao arvore) {
        return new ArvoreResponse(
                arvore.calcularAltura(),
                arvore.contarNos(),
                arvore.contarFinais());
    }
}
