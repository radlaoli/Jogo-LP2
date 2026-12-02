package com.LP2.Aventura_Solo.model.combate;

import lombok.Getter;

import com.LP2.Aventura_Solo.model.item.Item;

@Getter
public final class ResultadoCombate {
    private final String atacante;
    private final String alvo;
    private final int danoCausado;
    private final int danoRecebido;
    private final int energiaAtacante;
    private final int energiaAlvo;
    private final boolean alvoDerrotado;
    private final Item espolio;

    public ResultadoCombate(String atacante, String alvo, int danoCausado, int danoRecebido,
                            int energiaAtacante, int energiaAlvo, boolean alvoDerrotado, Item espolio) {
        this.atacante = atacante;
        this.alvo = alvo;
        this.danoCausado = danoCausado;
        this.danoRecebido = danoRecebido;
        this.energiaAtacante = energiaAtacante;
        this.energiaAlvo = energiaAlvo;
        this.alvoDerrotado = alvoDerrotado;
        this.espolio = espolio;
    }
}
