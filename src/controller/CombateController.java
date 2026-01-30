package controller;

import model.*;
import model.interfaces.Hacker;

import java.util.Scanner;

public class CombateController {

    private Operador agente;
    private Ameaca alvo;
    private Scanner leitor;
    private boolean protocoloAtivo;
    private int cicloAtual;

    public CombateController(Scanner leitor) {
        this.leitor = leitor;
        this.protocoloAtivo = false;
        this.cicloAtual = 0;
    }

    public boolean executarProtocoloCombate(Operador agente, Ameaca alvo) {
        this.agente = agente;
        this.alvo = alvo;
        this.protocoloAtivo = true;
        this.cicloAtual = 1;

        System.out.println("\n" + "=".repeat(50));
        System.out.println("⚔️  PROTOCOLO DE CONFRONTO INICIADO  ⚔️");
        System.out.println("=".repeat(50));

        while (protocoloAtivo && agente.getVida() > 0 && alvo.getVida() > 0) {
            System.out.println("\n[CICLO " + cicloAtual + "]");
            System.out.println("AGENTE: " + agente.getNome() + " | Integridade: " + agente.getVida() + "/" + agente.getVidaMaxima());
            System.out.println("AMEAÇA: " + alvo.getNome() + "   | Integridade: " + alvo.getVida() + "/" + alvo.getVidaMaxima());

            executarFaseDoAgente();

            if (alvo.getVida() > 0) {
                executarFaseDaAmeaca();
            }

            cicloAtual++;
        }

        boolean sucesso = agente.getVida() > 0;
        if (sucesso) {
            processarVitoria();
        } else {
            processarFalha();
        }

        return sucesso;
    }

    private void executarFaseDoAgente() {
        System.out.println("\n--- SUA VEZ ---");
        System.out.println("1. Executar Ataque Primário");
        System.out.println("2. Usar Habilidade Especial");
        System.out.println("3. Usar Item de Recuperação");
        System.out.print("> Ação: ");

        String acao = leitor.nextLine();

        switch (acao) {
            case "1":
                int dano = agente.atacar();
                System.out.println(" Você disparou contra o hostil causando " + dano + " de dano de impacto.");
                alvo.receberDano(dano);
                break;
            case "2":
                if (agente instanceof Hacker) {
                    ((Hacker) agente).usarMagia(alvo);
                } else {
                    int danoForte = (int)(agente.atacar() * 1.5);
                    System.out.println(" Você usou Sobrecarga Muscular! Dano massivo: " + danoForte);
                    alvo.receberDano(danoForte);
                }
                break;
            case "3":
                System.out.println(" Acessando inventário rápido...");
                // CORREÇÃO: Mudado de POCAO para POCAO_VIDA
                Item itemCura = agente.getInventario().buscarItemTipo(Item.TipoItem.POCAO_VIDA);
                if (itemCura != null) {
                    agente.usarItem(itemCura);
                    agente.getInventario().removerItem(itemCura);
                } else {
                    System.out.println(" [ERRO]: Nenhum injetor de cura disponível! Turno perdido.");
                }
                break;
            default:
                System.out.println(" [FALHA]: Comando não reconhecido. O sistema travou por um instante.");
        }
    }

    private void executarFaseDaAmeaca() {
        System.out.println("\n--- TURNO DA AMEAÇA ---");
        // Agora isso funciona porque adicionamos atacar() em Inimigo
        int danoInimigo = alvo.atacar();
        System.out.println(" " + alvo.getNome() + " contra-ataca causando " + danoInimigo + " de dano à sua integridade.");
        agente.receberDano(danoInimigo);
    }

    private void processarVitoria() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("✅ AMEAÇA NEUTRALIZADA");

        int xpGanha = alvo.getNivel() * 25;
        int creditosGanhos = alvo.getNivel() * 10;

        System.out.println("\n📊 Ganhos da Operação:");
        System.out.println("  + Dados de Experiência: " + xpGanha);
        System.out.println("  + Créditos: " + creditosGanhos);

        agente.getInventario().adicionarOuro(creditosGanhos);

        boolean upgradeSistema = agente.ganharExperiencia(xpGanha);
        if (upgradeSistema) {
            System.out.println("\n⏫ ATUALIZAÇÃO DE SISTEMA DISPONÍVEL! ⏫");
            System.out.println(agente.getNome() + " subiu para a versão " + agente.getNivel() + ".0!");
        }

        Item drop = alvo.tentarDroparItem();
        if (drop != null) {
            System.out.println("\n🎁 Loot detectado: " + drop.getNome());
            if (agente.getInventario().adicionarItem(drop)) {
                System.out.println("  Item transferido para o inventário.");
            } else {
                System.out.println("  Armazenamento cheio! O item foi descartado.");
            }
        }

        System.out.println("=".repeat(50));
    }

    private void processarFalha() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("❌ FALHA CRÍTICA DE SISTEMA");
        System.out.println(agente.getNome() + " foi desconectado forçadamente.");
        System.out.println("=".repeat(50));
    }
}