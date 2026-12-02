package com.LP2.Aventura_Solo.model.personagem;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;
import com.LP2.Aventura_Solo.model.combate.Combatente;

public final class Mago extends Aventureiro {

    private static final int PODER_MAGICO = 25;
    private static final int CUSTO_FEITICO = 8;

    public Mago(String nome, int energia) {
        super(nome, energia);
    }

    @Override
    public Classe getClasse() {
        return Classe.MAGO;
    }

    @Override
    public void atacar(Combatente alvo) throws EnergiaInsuficienteException {
        if (getEnergia() <= CUSTO_FEITICO) {
            throw new EnergiaInsuficienteException(getNome() + " não tem energia suficiente para lançar um feitiço.");
        }
        gastarEnergia(CUSTO_FEITICO);
        System.out.println(getNome() + " lançou um feitiço em " + alvo.getNome() + " e causou " + PODER_MAGICO + " de dano.");
        alvo.sofrerDano(PODER_MAGICO);
    }
}
