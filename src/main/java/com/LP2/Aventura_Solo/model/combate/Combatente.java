package com.LP2.Aventura_Solo.model.combate;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;

public interface Combatente {
    String getNome();
    int getEnergia();
    boolean estaVivo();
    void sofrerDano(int dano);
    void atacar(Combatente alvo) throws EnergiaInsuficienteException;
}
