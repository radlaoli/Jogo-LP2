package com.LP2.Aventura_Solo.model.item;
import java.util.ArrayList;
import java.util.List;

import com.LP2.Aventura_Solo.exception.ItemNaoEncontradoException;

public final class Inventario {
    private final int capacidade;
    private final List<Item> itens;

    public Inventario(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade do inventário deve ser maior que zero.");
        }
        this.capacidade = capacidade;
        this.itens = new ArrayList<>();
    }

    public boolean adicionar(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        if (this.itens.size() >= this.capacidade) {
            return false;
        }
        return this.itens.add(item);
    }

    public boolean remover(Item item) {
        return this.itens.remove(item);
    }

    public Item buscarPorNome(String nome) throws ItemNaoEncontradoException {
        for (Item item : itens) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                return item;
            }
        }
        throw new ItemNaoEncontradoException("Item \"" + nome + "\" não encontrado no inventário.");
    }

    public List<Item> filtrarPorRaridade(Item.Raridade raridade) {
        return itens.stream()
                .filter(item -> item.getRaridade() == raridade)
                .toList();
    }

    public <T extends Item> List<T> filtrarPorTipo(Class<T> tipo) {
        return itens.stream()
                .filter(tipo::isInstance)
                .map(tipo::cast)
                .toList();
    }

    public int calcularValorTotal() {
        return itens.stream().mapToInt(Item::getValor).sum();
    }

    public List<Item> getItens() {
        return List.copyOf(this.itens);
    }

    public int getCapacidade() { return capacidade; }
    public int getQuantidadeAtual() { return itens.size(); }
}
