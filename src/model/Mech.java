package model;

/**
 * Classe Dragao -> Agora representa um MECH COLOSSO.
 * Inimigo de nível chefe.
 */
public class Mech extends Ameaca {

    private String tipoArmamento; // Elemento

    public Mech(int nivel) {
        super("Mech Colosso",
                150 + (nivel * 30),
                20 + (nivel * 5),
                15 + (nivel * 3),
                200,
                100);
        setNivel(nivel);
        this.tipoArmamento = "Plasma";
        configurarDrops();
    }

    @Override
    public int atacar() {
        return getForca();
    }

    @Override
    public String realizarAcao(Operador alvo) {
        // Lógica de chefe
        int dano = atacar();
        alvo.receberDano(dano);
        return getNome() + " dispara Canhão de " + tipoArmamento + "! Dano massivo: " + dano;
    }

    @Override
    public String getSom() {
        return "⚠️ ALERTA SÍSMICO: PASSOS PESADOS DETECTADOS.";
    }

    @Override
    public String getDescricao() {
        return "Um robô gigante de guerra equipado com reatores nucleares.";
    }
}