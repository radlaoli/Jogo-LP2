package com.LP2.Aventura_Solo.model.personagem;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;
import com.LP2.Aventura_Solo.model.combate.Combatente;
import com.LP2.Aventura_Solo.model.item.Item;

public final class Chefe extends Inimigo {

    private int ataques;

    public Chefe(String nome, int energia, int dano, Item espolio) {
        super(nome, energia, dano, espolio);
    }

    @Override
    public void atacar(Combatente alvo) throws EnergiaInsuficienteException {
        ataques++;
        if (ataques % 3 != 0) {
            super.atacar(alvo);
            return;
        }
        exigirEnergia();
        int danoCritico = getDano() * 2;
        System.out.println(getNome() + " desferiu um golpe devastador em " + alvo.getNome() + " e causou " + danoCritico + " de dano.");
        alvo.sofrerDano(danoCritico);
    }
}
