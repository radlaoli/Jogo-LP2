package com.LP2.Aventura_Solo.model.personagem;

import lombok.Getter;

import com.LP2.Aventura_Solo.exception.EnergiaInsuficienteException;
import com.LP2.Aventura_Solo.model.combate.Combatente;

@Getter
public abstract class Personagem implements Combatente {

    private final String nome;
    private final int energiaMaxima;
    private int energia;

    protected Personagem(String nome, int energia, int energiaMaxima) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do personagem não pode ser vazio.");
        }
        if (energiaMaxima <= 0) {
            throw new IllegalArgumentException("A energia máxima deve ser maior que zero.");
        }
        if (energia < 0 || energia > energiaMaxima) {
            throw new IllegalArgumentException("Energia deve estar entre 0 e " + energiaMaxima + ".");
        }
        this.nome = nome;
        this.energia = energia;
        this.energiaMaxima = energiaMaxima;
    }

    public void recuperarEnergia(int quantidade) {
        this.energia = Math.min(energiaMaxima, this.energia + quantidade);
    }

    @Override
    public void sofrerDano(int dano) {
        gastarEnergia(dano);
    }

    @Override
    public boolean estaVivo() {
        return this.energia > 0;
    }

    protected void gastarEnergia(int quantidade) {
        this.energia = Math.max(0, this.energia - quantidade);
    }

    protected void exigirEnergia() throws EnergiaInsuficienteException {
        if (!estaVivo()) {
            throw new EnergiaInsuficienteException(nome + " está sem energia para atacar.");
        }
    }

    @Override
    public abstract void atacar(Combatente alvo) throws EnergiaInsuficienteException;
}
