package com.LP2.Aventura_Solo.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.LP2.Aventura_Solo.exception.AventuraFinalizadaException;
import com.LP2.Aventura_Solo.model.decisao.ArvoreDecisao;
import com.LP2.Aventura_Solo.model.decisao.NoDecisao;
import com.LP2.Aventura_Solo.service.DecisaoService;

@WebMvcTest(DecisaoController.class)
class DecisaoControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    DecisaoService decisaoService;

    @Test
    void deveRetornarSituacaoAtualQuandoConsultaDecisao() throws Exception {
        NoDecisao raiz = new NoDecisao("Um goblin aparece.",
                "Fugir", new NoDecisao("Você fugiu. FIM."),
                "Lutar", new NoDecisao("Você venceu. VITÓRIA!"));
        when(decisaoService.buscarArvore()).thenReturn(new ArvoreDecisao(raiz));

        mockMvc.perform(get("/decisao"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.situacao").value("Um goblin aparece."))
                .andExpect(jsonPath("$.opcaoEsquerda").value("Fugir"))
                .andExpect(jsonPath("$.opcaoDireita").value("Lutar"))
                .andExpect(jsonPath("$.fim").value(false));
    }

    @Test
    void deveRetornarConflitoQuandoEscolheDepoisDeUmFinal() throws Exception {
        when(decisaoService.escolherEsquerda())
                .thenThrow(new AventuraFinalizadaException("A aventura já chegou a um final. Reinicie para jogar de novo."));

        mockMvc.perform(post("/decisao/esquerda"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.erro").value("A aventura já chegou a um final. Reinicie para jogar de novo."));
    }
}
