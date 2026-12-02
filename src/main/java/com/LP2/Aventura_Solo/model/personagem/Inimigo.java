package com.LP2.Aventura_Solo.model.personagem;

import lombok.Getter;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;
import com.LP2.Aventura_Solo.model.combate.Combatente;
import com.LP2.Aventura_Solo.model.item.Item;

@Getter
public class Inimigo extends Personagem {

    private final int dano;
    private final Item espolio;

    public Inimigo(String nome, int energia, int dano, Item espolio) {
        super(nome, energia, energia);
        if (dano <= 0) {
            throw new IllegalArgumentException("O dano do inimigo deve ser maior que zero.");
        }
        this.dano = dano;
        this.espolio = espolio;
    }

    @Override
    public void atacar(Combatente alvo) throws EnergiaInsuficienteException {
        exigirEnergia();
        System.out.println(getNome() + " atacou " + alvo.getNome() + " e causou " + dano + " de dano.");
        alvo.sofrerDano(dano);
    }
}
