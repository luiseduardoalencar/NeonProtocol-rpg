package main;

import controller.JogoController;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe principal do Sistema Neon Protocol.
 * Ponto de entrada do programa.
 * Demonstra TRATAMENTO DE EXCEÇÕES com try-catch.
 */
public class Main {

    private static Scanner leitor;
    private static JogoController controladorSistema;

    public static void main(String[] args) {
        leitor = new Scanner(System.in);
        controladorSistema = new JogoController(leitor);

        boolean sistemaOperacional = true;

        // Loop principal com tratamento de exceções
        while (sistemaOperacional) {
            try {
                sistemaOperacional = carregarMenuPrincipal();
            } catch (InputMismatchException e) {
                System.out.println("\n[ERRO DE SINTAXE]: Entrada inválida! O sistema requer um número.");
                leitor.nextLine(); // Limpa o buffer de memória
            } catch (NumberFormatException e) {
                System.out.println("\n[ERRO DE DADOS]: Formato numérico incorreto.");
            } catch (Exception e) {
                System.out.println("\n[FALHA CRÍTICA]: Ocorreu um erro inesperado: " + e.getMessage());
                e.printStackTrace();
            }
        }

        System.out.println("\nEncerrando conexão com o servidor... [OFFLINE]");
        leitor.close();
    }

    private static boolean carregarMenuPrincipal() {
        limparTerminal();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║            NEON PROTOCOL - RPG SIMULATOR v2.0            ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║                                                          ║");
        System.out.println("║  [1] INICIAR NOVA SIMULAÇÃO                              ║");
        System.out.println("║  [2] PROTOCOLO DE REGRAS                                 ║");
        System.out.println("║  [3] DADOS DO SISTEMA (Sobre)                            ║");
        System.out.println("║  [4] DESCONECTAR                                         ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.print("\n> Digite o comando: ");

        int comando = Integer.parseInt(leitor.nextLine());

        switch (comando) {
            case 1:
                // CORREÇÃO DO ERRO: Chamando o método novo
                controladorSistema.inicializarSimulacao();
                // Reinicia o controlador para garantir estado limpo na próxima partida
                controladorSistema = new JogoController(leitor);
                return true;
            case 2:
                exibirRegras();
                return true;
            case 3:
                exibirDadosDoSistema();
                return true;
            case 4:
                return false;
            default:
                System.out.println("\n[COMANDO INVÁLIDO]: Opção não reconhecida pelo kernel.");
                aguardarEnter();
                return true;
        }
    }

    private static void exibirRegras() {
        limparTerminal();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                 PROTOCOLO DE SOBREVIVÊNCIA               ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Escolha seu Avatar:                                  ║");
        System.out.println("║     > Cyber-Soldado: Força bruta e Overclock.            ║");
        System.out.println("║     > Netrunner: Hacking e Dano Lógico.                  ║");
        System.out.println("║                                                          ║");
        System.out.println("║  2. Combate:                                             ║");
        System.out.println("║     O sistema opera em ciclos (turnos).                  ║");
        System.out.println("║     Gerencie sua Integridade (Vida) e Recursos.          ║");
        System.out.println("║                                                          ║");
        System.out.println("║  3. Progressão:                                          ║");
        System.out.println("║     Elimine Ameaças para coletar DADOS (XP) e Créditos.  ║");
        System.out.println("║     Faça upgrades no seu chassi ao subir de nível.       ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        aguardarEnter();
    }

    private static void exibirDadosDoSistema() {
        limparTerminal();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                   RELATÓRIO TÉCNICO                      ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  NEON PROTOCOL v2.0                                      ║");
        System.out.println("║  Simulação desenvolvida para avaliação de POO            ║");
        System.out.println("║                                                          ║");
        System.out.println("║  [CHECKLIST DE SISTEMA]                                  ║");
        System.out.println("║  ✓ Arquitetura: MVC (Model-View-Controller)              ║");
        System.out.println("║  ✓ Polimorfismo: Processamento dinâmico de ameaças       ║");
        System.out.println("║  ✓ Encapsulamento: Proteção de memória e dados           ║");
        System.out.println("║  ✓ Interfaces: Protocolos de Hardware e Software         ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        aguardarEnter();
    }

    private static void limparTerminal() {
        for (int i = 0; i < 5; i++) {
            System.out.println();
        }
    }

    private static void aguardarEnter() {
        System.out.print("\nPressione [ENTER] para continuar...");
        leitor.nextLine();
    }
}