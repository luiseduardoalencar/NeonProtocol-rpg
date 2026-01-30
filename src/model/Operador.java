package model;

import model.interfaces.Equipavel;
import model.interfaces.Hacker;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa o Agente controlado pelo usuário.
 */
public abstract class Operador extends Unidade implements Equipavel {

    private int dadosColetados; // XP
    private int dadosParaUpgrade;
    private Inventario inventario;
    private Map<String, Item> slotsInstalados; // Equipamentos

    public Operador(String nome, int vida, int forca, int defesa) {
        super(nome, vida, forca, defesa);
        this.dadosColetados = 0;
        this.dadosParaUpgrade = 100;
        this.inventario = new Inventario();
        this.slotsInstalados = new HashMap<>();
    }

    public boolean ganharExperiencia(int quantidade) {
        this.dadosColetados += quantidade;
        if (dadosColetados >= dadosParaUpgrade) {
            subirNivel();
            return true;
        }
        return false;
    }

    private void subirNivel() {
        setNivel(getNivel() + 1);
        dadosColetados -= dadosParaUpgrade;
        dadosParaUpgrade = (int)(dadosParaUpgrade * 1.5);

        // Bônus de upgrade de sistema
        setVida(getVidaMaxima() + 20);
        setForca(getForca() + 5);
        setDefesa(getDefesa() + 2);
    }

    // Sobrecarga: Cura por valor fixo
    public void curar(int pontos) {
        int novaIntegridade = Math.min(getVidaMaxima(), getVida() + pontos);
        setVida(novaIntegridade);
    }

    // Sobrecarga: Cura por Item (Patch)
    public void curar(Item pocao) {
        if (pocao.getTipo() == Item.TipoItem.POCAO_VIDA) {
            curar(pocao.getValor());
            System.out.println("Sistemas reparados. Integridade aumentada em " + pocao.getValor());
        }
    }

    public abstract int atacar();

    // Implementação da Interface Equipavel
    @Override
    public void equiparItem(Item item) {
        // Lógica simplificada de equipar
        if (item.getTipo() == Item.TipoItem.ARMA) {
            slotsInstalados.put("arma", item);
            setForca(getForca() + item.getValor());
            System.out.println("Módulo ofensivo instalado: " + item.getNome());
        }
        // ... outros tipos
    }

    @Override
    public Item desequiparItem(String slot) {
        if (slotsInstalados.containsKey(slot)) {
            Item removido = slotsInstalados.remove(slot);
            if (removido.getTipo() == Item.TipoItem.ARMA) {
                setForca(getForca() - removido.getValor());
            }
            return removido;
        }
        return null;
    }

    public String getBarraExperiencia() {
        // Barra visual de dados
        return "DADOS: [" + dadosColetados + "/" + dadosParaUpgrade + "]";
    }

    public Inventario getInventario() { return inventario; }

    public void usarItem(Item item) {
        if (item.getTipo() == Item.TipoItem.POCAO_VIDA) {
            curar(item);
        } else if (item.getTipo() == Item.TipoItem.POCAO_MANA) {
            // Implementado nas subclasses que usam energia
            if (this instanceof Hacker) {
                ((Hacker) this).recuperarMana(item.getValor());
            }
        }
    }
}