package model;

/**
 * Classe Guerreiro -> Agora representa um CYBER-SOLDADO.
 * Especialidade: Combate físico e Overclock de sistemas.
 */
public class Soldado extends Operador {

    private int overclock; // Antiga Fúria
    private int overclockMaximo;

    public Soldado(String nome) {
        // Alta integridade, alta potência
        super(nome, 120, 15, 8);
        this.overclockMaximo = 100;
        this.overclock = 0;
    }

    @Override
    public int atacar() {
        // Gera Overclock ao atacar
        setOverclock(overclock + 15);

        // Se estiver com Overclock cheio, dá dano crítico
        if (overclock >= 50) {
            System.out.println("⚡ SISTEMA EM OVERCLOCK! DANO AMPLIADO!");
            setOverclock(overclock - 50);
            return (int)(getForca() * 1.5);
        }
        return getForca();
    }

    @Override
    public String getDescricao() {
        return "══════════════════════════════════════════\n" +
                "⚔️  CLASSE: CYBER-SOLDADO [" + getNome() + "]\n" +
                "══════════════════════════════════════════\n" +
                "Unidade de combate pesado com chassi reforçado.\n" +
                "Gera calor (Overclock) para desferir golpes letais.\n" +
                "──────────────────────────────────────────\n" +
                "Versão: " + getNivel() + ".0\n" +
                "Integridade: " + getBarraVida() + "\n" +
                "Overclock: " + getBarraOverclock() + "\n" +
                getBarraExperiencia() + "\n" +
                "══════════════════════════════════════════";
    }

    public String getBarraOverclock() {
        int barraTotal = 10;
        int barraAtual = (int) ((double) overclock / overclockMaximo * barraTotal);
        StringBuilder barra = new StringBuilder("[");
        for (int i = 0; i < barraTotal; i++) {
            barra.append(i < barraAtual ? "⚡" : ".");
        }
        barra.append("] ").append(overclock).append("%");
        return barra.toString();
    }

    public void setOverclock(int valor) {
        if (valor > overclockMaximo) this.overclock = overclockMaximo;
        else this.overclock = Math.max(0, valor);
    }
}