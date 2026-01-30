package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Ameaca extends Unidade {

    private int xpRecompensa;
    private int creditosRecompensa;
    private List<Item> tabelaDeLoot;
    private double chanceDrop;

    public Ameaca(String nome, int vida, int forca, int defesa, int xp, int creditos) {
        super(nome, vida, forca, defesa);
        this.xpRecompensa = xp;
        this.creditosRecompensa = creditos;
        this.tabelaDeLoot = new ArrayList<>();
        this.chanceDrop = 0.3;
    }

    // CORREÇÃO IMPORTANTE: Adicionado o método abstrato atacar
    public abstract int atacar();

    public void adicionarDrop(Item item) {
        if (item != null) tabelaDeLoot.add(item);
    }

    public Item tentarDroparItem() {
        if (tabelaDeLoot.isEmpty()) return null;
        Random rnd = new Random();
        if (rnd.nextDouble() < chanceDrop) {
            return tabelaDeLoot.get(rnd.nextInt(tabelaDeLoot.size()));
        }
        return null;
    }

    public abstract String realizarAcao(Operador alvo);
    public abstract String getSom();

    protected void configurarDrops() {
        adicionarDrop(Item.criarPocaoVidaPequena());
    }

    public int getExperienciaConcedida() { return xpRecompensa; }
    public int getOuroConcedido() { return creditosRecompensa; }
}