package model;

import java.util.Random;

/**
 * Classe Slime -> Agora representa um DRONE DE SEGURANÇA.
 * Inimigo básico que patrulha a rede.
 */
public class Drone extends Ameaca {

    private String modelo; // Cor -> Modelo

    public Drone(int nivel) {
        super("Drone Sentinela",
                20 + (nivel * 5),
                5 + (nivel * 2),
                2 + nivel,
                15 + (nivel * 5),
                5 + (nivel * 2));
        setNivel(nivel);

        String[] modelos = {"MK-1", "Viper", "Scout", "Aranha"};
        this.modelo = modelos[new Random().nextInt(modelos.length)];
        setNome("Drone " + modelo);

        configurarDrops();
    }

    @Override
    public int atacar() {
        return getForca();
    }

    @Override
    public String realizarAcao(Operador alvo) {
        Random rnd = new Random();
        if (rnd.nextDouble() < 0.2) {
            return autoreparo();
        } else {
            int dano = atacar();
            alvo.receberDano(dano);
            return getNome() + " dispara laser causando " + dano + " de dano térmico.";
        }
    }

    private String autoreparo() {
        int reparo = 5;
        setVida(getVida() + reparo);
        return getNome() + " executa protocolo de auto-reparo (+5 Integridade).";
    }

    @Override
    public String getSom() {
        return "*BZZZT* Alvo localizado. *CLACK*";
    }

    @Override
    public String getDescricao() {
        return "Um pequeno drone autônomo modelo " + modelo + ".";
    }
}