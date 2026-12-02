package com.LP2.Aventura_Solo.model.personagem;

import java.util.Comparator;
import java.util.Optional;

import lombok.Getter;

import com.LP2.Aventura_Solo.exception.ItemNaoEncontradoException;
import com.LP2.Aventura_Solo.exception.MissaoIndisponivelException;
import com.LP2.Aventura_Solo.model.item.Arma;
import com.LP2.Aventura_Solo.model.item.Equipamento;
import com.LP2.Aventura_Solo.model.item.Inventario;
import com.LP2.Aventura_Solo.model.item.Item;
import com.LP2.Aventura_Solo.model.item.Pocao;
import com.LP2.Aventura_Solo.model.item.Usavel;
import com.LP2.Aventura_Solo.model.missao.Missao;
import com.LP2.Aventura_Solo.model.missao.Recompensa;

@Getter
public abstract class Aventureiro extends Personagem {

    public static final int ENERGIA_MAXIMA = 100;

    public enum Classe {
        GUERREIRO, MAGO
    }

    private final Inventario inventario;
    private Missao missaoAtiva;

    protected Aventureiro(String nome, int energia, int capacidadeInventario) {
        super(nome, energia, ENERGIA_MAXIMA);
        this.inventario = new Inventario(capacidadeInventario);
    }

    protected Aventureiro(String nome, int energia) {
        this(nome, energia, 5);
    }

    public abstract Classe getClasse();

    @Override
    public void sofrerDano(int dano) {
        super.sofrerDano(Math.max(0, dano - calcularDefesa()));
    }

    public int calcularDefesa() {
        return this.inventario.filtrarPorTipo(Equipamento.class).stream()
                .mapToInt(Equipamento::getDefesa)
                .sum();
    }

    public Optional<Arma> buscarMelhorArma() {
        return this.inventario.filtrarPorTipo(Arma.class).stream()
                .max(Comparator.comparingInt(Arma::getDano));
    }

    public void aceitarMissao(Missao missao) throws MissaoIndisponivelException {
        missao.iniciar();
        this.missaoAtiva = missao;
    }

    public Recompensa concluirMissaoAtiva() throws MissaoIndisponivelException {
        if (this.missaoAtiva == null) {
            throw new IllegalStateException("O aventureiro não possui nenhuma missão ativa.");
        }
        Recompensa recompensa = this.missaoAtiva.concluir();
        recuperarEnergia(recompensa.getEnergia());
        if (recompensa.getItem() != null) {
            this.inventario.adicionar(recompensa.getItem());
        }
        this.missaoAtiva = null;
        return recompensa;
    }

    public void usarItem(String nomeItem) throws ItemNaoEncontradoException {
        Item item = this.inventario.buscarPorNome(nomeItem);
        if (!(item instanceof Usavel)) {
            throw new IllegalStateException("O item \"" + nomeItem + "\" não pode ser usado.");
        }
        Usavel usavel = (Usavel) item;
        usavel.usar(this);
        if (item instanceof Pocao) {
            this.inventario.remover(item);
        }
    }
}
