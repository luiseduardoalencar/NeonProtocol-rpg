package model.interfaces;

import model.Unidade;

/**
 * Interface para unidades com processador lógico ofensivo (Netrunners).
 * No contexto Cyberpunk:
 * - Magia = Protocolo de Hack (Dano Lógico)
 * - Mana = Carga de Bateria/RAM
 */
public interface Hacker {

    /**
     * Executa um protocolo ofensivo contra um alvo.
     * @param alvo A ameaça que receberá o vírus/hack.
     */
    void usarMagia(Unidade alvo);

    /**
     * Retorna a carga atual da bateria.
     * @return Valor de Energia/Mana.
     */
    int getMana();

    /**
     * Define a carga da bateria.
     * @param mana Novo valor.
     */
    void setMana(int mana);

    /**
     * Capacidade máxima do banco de bateria.
     */
    int getManaMaxima();

    /**
     * Recarrega a bateria através de células de energia.
     * @param quantidade Valor a recuperar.
     */
    void recuperarMana(int quantidade);
}