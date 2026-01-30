package model;

/**
 * Classe base para todas as entidades do sistema (Agentes e Ameaças).
 * Substituição temática: Vida -> Integridade, Defesa -> Blindagem.
 */
public abstract class Unidade {

    private String nome;
    private int integridade;       // Antiga Vida
    private int integridadeMaxima;
    private int potencia;          // Antiga Força
    private int blindagem;         // Antiga Defesa
    private int versao;            // Antigo Nível

    public Unidade(String nome, int integridade, int potencia, int blindagem) {
        this.nome = nome;
        // CORREÇÃO AQUI: Usando o método setVida que já existe
        setVida(integridade);
        this.integridadeMaxima = integridade;
        setPotencia(potencia);
        setBlindagem(blindagem);
        this.versao = 1;
    }

    public abstract String getDescricao();

    /**
     * Calcula dano recebido considerando a blindagem.
     */
    public int receberDano(int dano) {
        int danoEfetivo = Math.max(1, dano - (blindagem / 2));
        this.integridade = Math.max(0, this.integridade - danoEfetivo);
        return danoEfetivo;
    }

    public boolean estaVivo() {
        return this.integridade > 0;
    }

    // Método visual de barra de vida
    public String getBarraVida() {
        int barraTotal = 20;
        int barraAtual = (int) ((double) integridade / integridadeMaxima * barraTotal);
        StringBuilder barra = new StringBuilder("[");
        for (int i = 0; i < barraTotal; i++) {
            barra.append(i < barraAtual ? "█" : "░");
        }
        barra.append("] ").append(integridade).append("/").append(integridadeMaxima);
        return barra.toString();
    }

    // Getters e Setters adaptados
    public String getNome() { return nome; }
    public void setNome(String nome) { if (nome != null) this.nome = nome; }

    public int getVida() { return integridade; } // Mantive nome do método para compatibilidade

    // Este é o método que o construtor agora chama corretamente
    public void setVida(int vida) { this.integridade = vida; }

    public int getVidaMaxima() { return integridadeMaxima; }

    public int getForca() { return potencia; } // Mantive nome p/ compatibilidade
    public void setForca(int forca) { this.potencia = forca; } // Renomeado internamente
    public void setPotencia(int potencia) { this.potencia = potencia; }

    public int getDefesa() { return blindagem; }
    public void setDefesa(int defesa) { this.blindagem = defesa; }
    public void setBlindagem(int blindagem) { this.blindagem = blindagem; }

    public int getNivel() { return versao; }
    public void setNivel(int nivel) { this.versao = nivel; }
}