# Neon Protocol - RPG Simulator

## Trabalho Final - Programação Orientada a Objetos (POO)

Um simulador de combate tático por turnos com temática Cyberpunk desenvolvido em Java, demonstrando a aplicação prática dos pilares da Programação Orientada a Objetos.

---

## 📋 Descrição do Projeto

**Neon Protocol** é um RPG textual ambientado em *Neo-Teresina 2077*. O sistema permite que o usuário assuma o papel de um Operador (Soldado ou Netrunner), enfrente ameaças cibernéticas (Drones e Mechs) e gerencie recursos de hardware.

O objetivo principal do projeto não é apenas a jogabilidade, mas a arquitetura robusta de software baseada em **Herança**, **Polimorfismo**, **Encapsulamento** e **Interfaces**.

---

## 🏗️ Arquitetura do Sistema

### Estrutura de Pacotes

```
src/
├── model/                    # Classes de domínio (Núcleo do sistema)
│   ├── interfaces/           # Contratos de comportamento
│   │   ├── Hacker.java       # Interface para unidades com capacidade de dano lógico
│   │   └── Equipavel.java    # Interface para instalação de módulos de hardware
│   ├── Unidade.java          # Classe abstrata base (antigo Personagem)
│   ├── Operador.java         # Classe abstrata para o jogador (antigo Heroi)
│   ├── Soldado.java          # Especialista em força bruta e overclock
│   ├── Netrunner.java        # Especialista em hacking e bateria
│   ├── Ameaca.java           # Classe abstrata para inimigos (antigo Inimigo)
│   ├── Drone.java            # Inimigo comum (patrulha)
│   ├── Mech.java             # Inimigo nível chefe (Colosso)
│   ├── Item.java             # Representa Patches, Células de Energia e Hardware
│   └── Inventario.java       # Gestão de recursos (usa ArrayList)
├── controller/               # Camada de Controle
│   ├── CombateController.java    # Gerencia o protocolo de confronto (turnos)
│   └── JogoController.java       # Gerencia o ciclo de vida da missão
└── main/                     # Ponto de Entrada
    └── Main.java             # Interface de terminal e tratamento de exceções

```

---

## 🎯 Conceitos de POO Aplicados

### 1. Abstração e Herança

**Classe Abstrata Base:** `Unidade`

* Define atributos vitais: `integridade` (vida), `processamento` (força), `firewall` (defesa), `versao` (nível).
* Define contratos obrigatórios: `getDescricao()`.

**Hierarquia de Operadores:**

```
Unidade (abstract)
    └── Operador (abstract)
        ├── Soldado (Concreto)
        └── Netrunner (Concreto)

```

**Hierarquia de Ameaças:**

```
Unidade (abstract)
    └── Ameaca (abstract)
        ├── Drone (Concreto)
        └── Mech (Concreto)

```

### 2. Encapsulamento

Todos os atributos sensíveis são protegidos (`private`) e acessados apenas via métodos controlados, garantindo a integridade dos dados:

```java
// Exemplo em Unidade.java
public void setIntegridade(int valor) {
    if (valor < 0) {
        this.integridade = 0;
    } else if (valor > integridadeMaxima) {
        this.integridade = integridadeMaxima;
    } else {
        this.integridade = valor;
    }
}

```

### 3. Polimorfismo

**Sobrescrita (@Override):**
O método `executarAtaque()` comporta-se de forma diferente dependendo da classe instanciada:

* **Soldado:** Gera "Overclock" a cada ataque e causa dano crítico quando a barra enche.
* **Netrunner:** Realiza ataques padrão, mas foca em usar métodos da interface `Hacker`.

**Sobrecarga (Overload):**
O método de recuperação foi sobrecarregado para flexibilidade:

1. `reparar(int pontos)`: Recupera um valor numérico fixo.
2. `usarPatch(Item patch)`: Recupera baseado no objeto Item passado como parâmetro.

### 4. Interfaces

**Interface `Hacker`:**
Define o contrato para manipulação de sistemas lógicos.

* Métodos: `executarHack()`, `recuperarBateria()`.
* Implementação: Exclusiva da classe `Netrunner`.

**Interface `Equipavel`:**
Define o contrato para acoplamento de hardware.

* Métodos: `equiparItem()`, `desequiparItem()`.
* Implementação: Classe `Operador`.

### 5. Coleções (Java Collections)

O sistema utiliza `ArrayList<Item>` na classe `Inventario` para gerenciamento dinâmico de recursos, permitindo adição e remoção de itens sem tamanho fixo de vetor.

### 6. Tratamento de Exceções

O menu principal (`Main.java`) implementa blocos `try-catch` para garantir que o programa não feche abruptamente caso o usuário digite letras onde se esperam números.

---

## 📊 Diagrama de Classes (Resumo)

```mermaid
classDiagram
    class Unidade {
        <<Abstract>>
        -integridade: int
        -processamento: int
        -firewall: int
        +receberDano(int)
    }

    class Operador {
        <<Abstract>>
        -dadosColetados: int
        +reparar()
        +atualizarFirmware()
    }

    class Ameaca {
        <<Abstract>>
        -recompensaDados: int
        +realizarAcao()
    }

    class Hacker {
        <<Interface>>
        +executarHack()
        +recuperarBateria()
    }

    Unidade <|-- Operador
    Unidade <|-- Ameaca
    Operador <|-- Soldado
    Operador <|-- Netrunner
    Netrunner ..|> Hacker
    Ameaca <|-- Drone
    Ameaca <|-- Mech

```

---

## 🎮 Funcionalidades

### Menu do Sistema

1. **Iniciar Simulação**: Cria um novo Operador e inicia a missão.
2. **Protocolo de Regras**: Explica a mecânica de combate e atributos.
3. **Dados do Sistema**: Exibe os créditos e tecnologias usadas.
4. **Desconectar**: Encerra a aplicação.

### Mecânica de Missão

* **Exploração**: O jogador navega por setores gerados proceduralmente.
* **Eventos**: Chance de encontrar Créditos abandonados ou Ameaças hostis.
* **Loot**: Inimigos derrotados podem dropar itens (Patches de Correção).
* **Boss Fight**: Aparição de Mechs (Colossos) em setores avançados.

---

## 🚀 Como Executar

### Pré-requisitos

* Java JDK 8 ou superior instalado.

### Compilação via Terminal

Navegue até a pasta `src` do projeto:

```bash
javac -d ../bin main/Main.java controller/*.java model/*.java model/interfaces/*.java

```

### Execução

```bash
cd ../bin
java main.Main

```

---

## 📁 Dicionário de Arquivos

| Arquivo | Responsabilidade |
| --- | --- |
| `Unidade.java` | Base para todas as entidades (Vida/Integridade). |
| `Operador.java` | Base para o personagem do jogador (XP/Dados). |
| `Soldado.java` | Classe focada em dano físico e mecânica de Overclock. |
| `Netrunner.java` | Classe focada em hacks e gerenciamento de Bateria. |
| `Ameaca.java` | Base para IA dos inimigos. |
| `Drone.java` | Inimigo comum, possui variantes de modelo. |
| `Mech.java` | Inimigo forte, possui alta blindagem. |
| `CombateController` | Gerencia o loop de batalha e turnos. |
| `JogoController` | Gerencia o menu de exploração e inventário. |

---

## ✅ Checklist de Avaliação

* [x] **Abstração:** Uso correto de classes abstratas para evitar duplicação de código.
* [x] **Herança:** Hierarquias claras entre Unidade -> Operador/Ameaca.
* [x] **Encapsulamento:** Proteção total dos atributos de classe.
* [x] **Polimorfismo:** Métodos de ataque e recuperação com comportamentos distintos.
* [x] **Interfaces:** Uso prático de interfaces para capacidades específicas (Hack).
* [x] **Tratamento de Erros:** Sistema robusto contra entradas inválidas do usuário.