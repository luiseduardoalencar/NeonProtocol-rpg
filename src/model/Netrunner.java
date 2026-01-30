package model;

import model.interfaces.Hacker;

/**
 * Classe Mago -> Agora representa um NETRUNNER.
 * Especialidade: Hacks de combate e Dano Lógico.
 */
public class Netrunner extends Operador implements Hacker {

    private int bateria; // Antiga Mana
    private int bateriaMaxima;
    private int capacidadeHack; // Antiga Inteligência

    public Netrunner(String nome) {
        // Menos integridade física, alto dano lógico
        super(nome, 80, 8, 5);
        this.bateriaMaxima = 100;
        this.bateria = bateriaMaxima;
        this.capacidadeHack = 15;
    }

    @Override
    public int atacar() {
        // Ataque básico de curto alcance (Adaga elétrica)
        return getForca();
    }

    @Override
    public void usarMagia(Unidade alvo) {
        int custoHack = 20;
        if (bateria >= custoHack) {
            bateria -= custoHack;
            int danoLogico = capacidadeHack * 2;
            System.out.println("💾 EXECUTANDO PROTOCOLO 'BURN_OUT.EXE'...");
            System.out.println("   O sistema do alvo sofreu curto-circuito!");
            alvo.receberDano(danoLogico);
        } else {
            System.out.println("⚠️ ERRO: Bateria insuficiente para executar hack.");
        }
    }

    @Override
    public int getMana() { return bateria; } // Compatibilidade

    @Override
    public void setMana(int mana) { this.bateria = mana; }

    @Override
    public int getManaMaxima() { return bateriaMaxima; }

    @Override
    public void recuperarMana(int valor) {
        this.bateria = Math.min(bateriaMaxima, bateria + valor);
        System.out.println("🔋 Bateria recarregada em " + valor + " unidades.");
    }

    @Override
    public String getDescricao() {
        return "══════════════════════════════════════════\n" +
                "💻 CLASSE: NETRUNNER [" + getNome() + "]\n" +
                "══════════════════════════════════════════\n" +
                "Especialista em guerra cibernética.\n" +
                "Usa bateria para fritar os circuitos inimigos.\n" +
                "──────────────────────────────────────────\n" +
                "Versão: " + getNivel() + ".0\n" +
                "Integridade: " + getBarraVida() + "\n" +
                "Bateria: " + getBarraBateria() + "\n" +
                getBarraExperiencia() + "\n" +
                "══════════════════════════════════════════";
    }

    public String getBarraBateria() {
        return "[" + bateria + "/" + bateriaMaxima + "]⚡";
    }
}