package com.LP2.Aventura_Solo.model.personagem;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;
import com.LP2.Aventura_Solo.model.combate.Combatente;
import com.LP2.Aventura_Solo.model.item.Arma;

public final class Guerreiro extends Aventureiro {

    private static final int FORCA_BASE = 12;

    public Guerreiro(String nome, int energia) {
        super(nome, energia);
    }

    @Override
    public Classe getClasse() {
        return Classe.GUERREIRO;
    }

    @Override
    public void atacar(Combatente alvo) throws EnergiaInsuficienteException {
        exigirEnergia();
        int dano = FORCA_BASE + buscarMelhorArma().map(Arma::getDano).orElse(0);
        System.out.println(getNome() + " atacou " + alvo.getNome() + " com golpe de espada e causou " + dano + " de dano.");
        alvo.sofrerDano(dano);
    }
}
