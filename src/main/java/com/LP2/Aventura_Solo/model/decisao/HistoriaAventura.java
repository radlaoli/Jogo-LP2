package com.LP2.Aventura_Solo.model.decisao;

public final class HistoriaAventura {

    private HistoriaAventura() {
    }

    public static NoDecisao montar() {
        NoDecisao enfrentarEsqueleto = new NoDecisao(
                "Você vence o Esqueleto Guardião, pega a Espada de Ferro e entra no castelo pela passagem secreta, "
                        + "surpreendendo o Lorde Negro. VITÓRIA!");
        NoDecisao esgueirar = new NoDecisao(
                "O Morcego Gigante denuncia sua posição e o Esqueleto Guardião bloqueia a saída. "
                        + "Você fica preso nos ecos da caverna. FIM.");
        NoDecisao caverna = new NoDecisao(
                "Dentro da Caverna dos Ecos, o Esqueleto Guardião protege uma passagem secreta para o castelo.",
                "Enfrentar o Esqueleto Guardião", enfrentarEsqueleto,
                "Esgueirar-se pelas sombras", esgueirar);

        NoDecisao trilha = new NoDecisao(
                "A trilha ao redor da montanha é longa demais e a noite cai. "
                        + "Você volta para a vila sem completar a aventura. FIM.");
        NoDecisao goblin = new NoDecisao(
                "O Goblin Batedor foge para a Caverna dos Ecos. Na entrada, morcegos gigantes se agitam.",
                "Entrar na caverna em silêncio", caverna,
                "Contornar a montanha pela trilha", trilha);

        NoDecisao cuidarDoLobo = new NoDecisao(
                "O Lobo Sombrio vira seu companheiro e mostra um atalho até o castelo. "
                        + "Juntos, vocês derrotam o Lorde Negro. VITÓRIA!");
        NoDecisao lutarCavaleiro = new NoDecisao(
                "Você derrota o Cavaleiro Maldito, mas chega exausto à sala do trono e o Lorde Negro vence. FIM.");
        NoDecisao fingirRendicao = new NoDecisao(
                "Levado como prisioneiro até o Lorde Negro, você o ataca de surpresa e liberta o reino. VITÓRIA!");
        NoDecisao portao = new NoDecisao(
                "No portão do Castelo do Lorde Negro, o Cavaleiro Maldito exige que você se renda.",
                "Lutar contra o Cavaleiro Maldito", lutarCavaleiro,
                "Fingir rendição", fingirRendicao);
        NoDecisao lobo = new NoDecisao(
                "Você encontra o Lobo Sombrio ferido. Ao fundo, avista as torres do Castelo do Lorde Negro.",
                "Cuidar do lobo", cuidarDoLobo,
                "Seguir direto para o castelo", portao);

        return new NoDecisao(
                "Na entrada da Floresta Sombria, você vê pegadas de goblin e ouve um uivo ao longe.",
                "Seguir as pegadas do Goblin Batedor", goblin,
                "Ir na direção do uivo do Lobo Sombrio", lobo);
    }
}
