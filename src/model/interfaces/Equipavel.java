package model.interfaces;

import model.Item;

/**
 * Interface para agentes capazes de acoplar hardware externo.
 * Adaptação: Equipar -> Instalar Módulo.
 */
public interface Equipavel {

    /**
     * Instala um módulo (item) no chassi do agente.
     * @param item O hardware a ser instalado.
     */
    void equiparItem(Item item);

    /**
     * Remove um módulo de um slot específico.
     * @param slot O local do hardware (ex: "arma", "placa_logica").
     * @return O item removido.
     */
    Item desequiparItem(String slot);
}