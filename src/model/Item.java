package model;

/**
 * Representa um recurso ou módulo de hardware.
 * Adaptação Cyberpunk: Poções -> Patches/Células.
 */
public class Item {

    // Tipos adaptados para tecnologia
    public enum TipoItem {
        POCAO_VIDA("Patch de Integridade", "Restaura integridade do chassi"),
        POCAO_MANA("Célula de Energia", "Recarrega bateria/RAM"),
        ARMA("Módulo Ofensivo", "Aumenta potência de ataque"),
        ARMADURA("Blindagem", "Aumenta resistência a danos"),
        ACESSORIO("Chip de Modificação", "Efeitos variados");

        private final String nome;
        private final String descricao;

        TipoItem(String nome, String descricao) {
            this.nome = nome;
            this.descricao = descricao;
        }

        public String getNome() { return nome; }
        public String getDescricao() { return descricao; }
    }

    private String nome;
    private TipoItem tipo;
    private int valor; // Valor de restauração ou atributo
    private boolean consumivel; // Se é gasto ao usar

    public Item(String nome, TipoItem tipo, int valor, boolean consumivel) {
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
        this.consumivel = consumivel;
    }

    @Override
    public String toString() {
        String info = "[" + tipo.getNome() + "] " + nome;
        if (valor > 0) {
            info += " (Potência: " + valor + ")";
        }
        return info;
    }

    // ========== MÉTODOS FÁBRICA (FACTORY) ==========

    public static Item criarPocaoVidaPequena() {
        return new Item("Patch v1.0", TipoItem.POCAO_VIDA, 30, true);
    }

    public static Item criarPocaoVidaMedia() {
        return new Item("Patch v2.5 (Estável)", TipoItem.POCAO_VIDA, 60, true);
    }

    public static Item criarPocaoManaPequena() {
        return new Item("Bateria de Lítio", TipoItem.POCAO_MANA, 20, true);
    }

    public static Item criarEspadaSimples() {
        return new Item("Lâmina de Carbono", TipoItem.ARMA, 5, false);
    }

    public static Item criarEspadaDeAco() {
        return new Item("Katana Térmica", TipoItem.ARMA, 10, false);
    }

    // Getters
    public String getNome() { return nome; }
    public TipoItem getTipo() { return tipo; }
    public int getValor() { return valor; }
    public boolean isConsumivel() { return consumivel; }
}