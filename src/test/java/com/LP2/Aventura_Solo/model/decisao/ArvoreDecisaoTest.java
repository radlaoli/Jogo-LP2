package com.LP2.Aventura_Solo.model.decisao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.LP2.Aventura_Solo.exception.AventuraFinalizadaException;

class ArvoreDecisaoTest {

    private NoDecisao raiz;
    private NoDecisao fugir;
    private ArvoreDecisao arvore;

    @BeforeEach
    void preparar() {
        fugir = new NoDecisao("Você fugiu da floresta. FIM.");
        NoDecisao vencer = new NoDecisao("Você venceu o goblin. VITÓRIA!");
        NoDecisao perder = new NoDecisao("O goblin venceu. FIM.");
        NoDecisao lutar = new NoDecisao("O goblin ataca.", "Atacar", vencer, "Defender", perder);
        raiz = new NoDecisao("Um goblin aparece.", "Fugir", fugir, "Lutar", lutar);
        arvore = new ArvoreDecisao(raiz);
    }

    @Test
    void deveIrParaFilhoEsquerdoERegistrarCaminhoQuandoEscolheEsquerda() throws Exception {
        NoDecisao atual = arvore.escolherEsquerda();

        assertSame(fugir, atual);
        assertEquals(List.of("Fugir"), arvore.getCaminho());
    }

    @Test
    void deveChegarAUmFinalQuandoPercorreAteUmaFolha() throws Exception {
        arvore.escolherDireita();

        NoDecisao atual = arvore.escolherEsquerda();

        assertTrue(atual.ehFinal());
        assertEquals(List.of("Lutar", "Atacar"), arvore.getCaminho());
    }

    @Test
    void deveLancarExcecaoQuandoEscolheDepoisDeUmFinal() throws Exception {
        arvore.escolherEsquerda();

        assertThrows(AventuraFinalizadaException.class, () -> arvore.escolherDireita());
        assertEquals(List.of("Fugir"), arvore.getCaminho());
    }

    @Test
    void deveVoltarParaRaizELimparCaminhoQuandoReinicia() throws Exception {
        arvore.escolherDireita();

        arvore.reiniciar();

        assertSame(raiz, arvore.getAtual());
        assertTrue(arvore.getCaminho().isEmpty());
    }

    @Test
    void deveCalcularAlturaNosEFinaisPorRecursaoQuandoArvoreTemTresNiveis() {
        assertEquals(3, arvore.calcularAltura());
        assertEquals(5, arvore.contarNos());
        assertEquals(3, arvore.contarFinais());
    }

    @Test
    void deveTerSeisFinaisQuandoHistoriaDaAventuraEMontada() {
        ArvoreDecisao historia = new ArvoreDecisao(HistoriaAventura.montar());

        int finais = historia.contarFinais();

        assertEquals(6, finais);
        assertEquals(11, historia.contarNos());
        assertEquals(4, historia.calcularAltura());
    }
}
