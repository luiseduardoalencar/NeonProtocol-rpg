package controller;

import model.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Controlador principal da Simulação.
 * Gerencia o fluxo de missões, menus e progressão do agente.
 */
public class JogoController {

    private Operador agente; // Renomeado de 'jogador' para 'agente'
    private CombateController controladorDeCombate;
    private ArrayList<Ameaca> ameacasDetectadas; // Renomeado de 'inimigosDisponiveis'
    private Scanner leitor;
    private boolean missaoAtiva;
    private int operacoesBemSucedidas;
    private int setorAtual;

    public JogoController(Scanner leitor) {
        this.leitor = leitor;
        this.controladorDeCombate = new CombateController(leitor);
        this.ameacasDetectadas = new ArrayList<>();
        this.missaoAtiva = false;
        this.operacoesBemSucedidas = 0;
        this.setorAtual = 1;
    }

    public void inicializarSimulacao() {
        missaoAtiva = true;
        operacoesBemSucedidas = 0;
        setorAtual = 1;

        carregarBoot();
        configurarOperador();
        equiparLoadoutInicial();

        executarCicloPrincipal();
    }

    private void carregarBoot() {
        System.out.println("\nInicializando protocolos neurais...");
        System.out.println("Carregando ambiente virtual: Neo-Teresina 2077...");
        System.out.println("Conexão estabelecida.\n");
    }

    private void configurarOperador() {
        System.out.println("=== CONFIGURAÇÃO DE AVATAR ===");
        System.out.print("Digite o codinome do seu Agente: ");
        String codinome = leitor.nextLine();

        System.out.println("\nSelecione sua Classe de Combate:");
        System.out.println("1. Cyber-Soldado (Especialista em força bruta e blindagem)");
        System.out.println("2. Netrunner (Especialista em hacks e dano lógico)");
        System.out.print("> Opção: ");

        int escolha = 0;
        try {
            escolha = Integer.parseInt(leitor.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("[ALERTA]: Entrada inválida. Atribuindo classe padrão.");
        }

        if (escolha == 2) {
            agente = new Netrunner(codinome); // Netrunner
            System.out.println("\n[SISTEMA]: Classe Netrunner autenticada.");
        } else {
            agente = new Soldado(codinome); // Soldado
            System.out.println("\n[SISTEMA]: Classe Cyber-Soldado autenticada.");
        }
    }

    private void equiparLoadoutInicial() {
        System.out.println("[LOGISTICA]: Enviando pacote de suprimentos inicial...");

        // CORREÇÃO AQUI: POCAO -> POCAO_VIDA e adicionado 'true' (consumível)
        agente.getInventario().adicionarItem(new Item("Injetor de Cura v1", Item.TipoItem.POCAO_VIDA, 20, true));
        agente.getInventario().adicionarItem(new Item("Injetor de Cura v1", Item.TipoItem.POCAO_VIDA, 20, true));
    }

    private void executarCicloPrincipal() {
        while (missaoAtiva && agente.getVida() > 0) {
            System.out.println("\n--- SETOR " + setorAtual + " ---");
            System.out.println("1. Explorar o setor (Procurar hostis)");
            System.out.println("2. Acessar Terminal de Inventário");
            System.out.println("3. Acessar Estação de Reparo (Descansar)");
            System.out.println("4. Abortar Missão");
            System.out.print("> Comando: ");

            String entrada = leitor.nextLine();

            switch (entrada) {
                case "1":
                    explorarSetor();
                    break;
                case "2":
                    gerenciarInventario();
                    break;
                case "3":
                    acessarEstacaoReparo();
                    break;
                case "4":
                    System.out.println("Abortando missão...");
                    missaoAtiva = false;
                    break;
                default:
                    System.out.println("[ERRO]: Comando desconhecido.");
            }
        }

        if (agente.getVida() <= 0) {
            sistemaComprometido();
        }
    }

    private void explorarSetor() {
        System.out.println("\nEscaneando área...");

        Random rng = new Random();
        int chance = rng.nextInt(100);

        if (chance < 20) {
            System.out.println("O setor parece limpo. Você encontrou alguns créditos perdidos.");
            agente.getInventario().adicionarOuro(10 + rng.nextInt(20));
        } else {
            Ameaca ameaca = gerarAmeacaAleatoria();
            System.out.println("⚠️ ALERTA: Assinatura hostil detectada! " + ameaca.getNome() + " se aproxima!");

            boolean vitoria = controladorDeCombate.executarProtocoloCombate(agente, ameaca);

            if (vitoria) {
                operacoesBemSucedidas++;
                setorAtual++;
                System.out.println("Setor pacificado. Avançando para próxima zona.");
            }
        }
    }

    private Ameaca gerarAmeacaAleatoria() {
        Random rng = new Random();
        int nivelAmeaca = 1 + (setorAtual / 2);

        if (rng.nextBoolean()) {
            return new Drone(nivelAmeaca);
        } else {
            return new Mech(nivelAmeaca);
        }
    }

    private void gerenciarInventario() {
        boolean noMenu = true;
        while (noMenu) {
            agente.getInventario().exibirInventario();
            System.out.println("\n[MENU INVENTARIO]");
            System.out.println("1. Usar Item");
            System.out.println("2. Voltar");
            System.out.print("> Opção: ");

            String op = leitor.nextLine();
            if (op.equals("1")) {
                System.out.print("Digite o índice do item para usar: ");
                try {
                    int indice = Integer.parseInt(leitor.nextLine());
                    Item item = agente.getInventario().getItem(indice);
                    if (item != null) {
                        agente.usarItem(item);
                        // Se for consumível, remove
                        if (item.isConsumivel()) {
                            agente.getInventario().removerItem(item);
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Índice inválido.");
                }
            } else if (op.equals("2")) {
                noMenu = false;
            }
        }
    }

    private void acessarEstacaoReparo() {
        System.out.println("\nConectando à estação de reparo...");
        int recuperacao = 20;
        agente.curar(recuperacao);
        System.out.println("Sistemas auxiliares reiniciados. Integridade restaurada em " + recuperacao + " pontos.");
    }

    private void sistemaComprometido() {
        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                ⚠️ SISTEMA COMPROMETIDO ⚠️                ║");
        System.out.println("║                                                          ║");
        System.out.println("║     Sinal do agente perdido...                           ║");
        System.out.println("║                                                          ║");
        System.out.println("║     RELATÓRIO PÓS-MISSÃO:                                ║");
        System.out.println("║     • Nível de Acesso: " + String.format("%-3d", agente.getNivel()) + "                           ║");
        System.out.println("║     • Ameaças Neutralizadas: " + String.format("%-3d", operacoesBemSucedidas) + "                     ║");
        System.out.println("║     • Setor Alcançado: " + String.format("%-3d", setorAtual) + "                           ║");
        System.out.println("║                                                          ║");
        System.out.println("║     Simulação encerrada.                                 ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}