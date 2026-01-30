package model;

import java.util.ArrayList;

public class Inventario {

    private ArrayList<Item> itens;
    private int capacidadeMaxima;
    private int creditos; // Ouro

    public Inventario() {
        this.itens = new ArrayList<>();
        this.capacidadeMaxima = 20;
        this.creditos = 0;
    }

    public boolean adicionarItem(Item item) {
        if (itens.size() < capacidadeMaxima) {
            itens.add(item);
            return true;
        }
        return false;
    }

    public void removerItem(Item item) {
        itens.remove(item);
    }

    public void adicionarOuro(int qtd) { // Mantive nome do metodo
        this.creditos += qtd;
    }

    // Método auxiliar para buscar item por tipo (usado no controller)
    public Item buscarItemTipo(Item.TipoItem tipo) {
        for (Item i : itens) {
            if (i.getTipo() == tipo) return i;
        }
        return null;
    }

    public Item getItem(int index) {
        if (index >= 0 && index < itens.size()) {
            return itens.get(index);
        }
        return null;
    }

    public void exibirInventario() {
        System.out.println("=== ARMAZENAMENTO ===");
        System.out.println("Créditos: $" + creditos);
        for (int i = 0; i < itens.size(); i++) {
            System.out.println(i + ". " + itens.get(i));
        }
    }
}