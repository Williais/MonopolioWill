# Monopoly — Jogo de Tabuleiro em Console (Java)

Aplicação de console inspirada no clássico jogo de tabuleiro **Monopoly**, desenvolvida em Java com foco em **Programação Orientada a Objetos**, **baixo acoplamento**, **testabilidade** e aplicação prática de **Padrões de Projeto GoF**.

---

## Funcionalidades Implementadas

- **Configuração de Partida:** suporte a 2 ou mais jogadores, definição de nome, personagem, saldo inicial, limite de rodadas (opcional) e sorteio da ordem de jogada.
- **Movimentação Circular:** rolagem de dois dados, avanço pelo tabuleiro de 16 casas e recompensa automática ao completar uma volta pela casa de Início.
- **Propriedades e Melhorias:** aquisição de terrenos e empresas, cobrança automática de aluguel e sistema de melhorias (até 3 níveis em terrenos).
- **Casas Especiais:** Início, Propriedades (Terrenos e Empresas), Sorte ou Revés, Imposto, Prisão e Descanso.
- **Negociações:** troca de propriedades e valores financeiros entre jogadores com validação de posse, saldo e estado.
- **Gestão de Dívidas e Falência:** jogadores sem saldo entram em estado de dívida, podendo vender propriedades ao banco (50% do valor) ou negociar com outros jogadores antes de quitar a pendência ou declarar falência.
- **Encerramento e Ranking:** a partida termina quando resta apenas um jogador solvente ou ao atingir o limite de rodadas, exibindo o vencedor e o resumo patrimonial.

---

## Padrões de Projeto Aplicados (GoF)

| Padrão | Categoria | Classes Envolvidas | Problema Resolvido |
| :--- | :--- | :--- | :--- |
| **Builder** | Criacional | `TabuleiroBuilder`, `TabuleiroPadraoDirector`, `PartidaBuilder` | Montagem fluente e validada do tabuleiro e da partida, evitando construtores extensos. |
| **Strategy** | Comportamental | `CalculoAluguelStrategy`, `AluguelTerreno`, `AluguelEmpresa` | Isola as diferentes fórmulas de cálculo de aluguel sem condicionais na classe `Propriedade`. |
| **State** | Comportamental | `EstadoJogador`, `EstadoLivre`, `EstadoPreso`, `EstadoEmDivida`, `EstadoFalido` | Encapsula o comportamento e as restrições do jogador conforme sua situação na partida. |
| **Command** | Comportamental | `CartaCommand`, `CartaGanharDinheiro`, `CartaPagarTaxa`, `CartaMoverPara` | Encapsula os efeitos das cartas de Sorte ou Revés como objetos executáveis e extensíveis. |
| **Observer** | Comportamental | `JogoObserver`, `EventoJogo`, `ConsoleObserver` | Desacopla o motor do jogo da camada de exibição, permitindo notificar eventos sem depender do console. |
| **Facade** | Estrutural | `JogoFacade` | Centraliza e simplifica o acesso da interface de console às operações do domínio. |

---

## Estrutura do Projeto

```text
src/
├── main/java/com/monopolio/
│   ├── application/
│   │   ├── observer/
│   │   │   ├── EventoJogo.java
│   │   │   └── JogoObserver.java
│   │   └── JogoFacade.java
│   ├── cli/
│   │   ├── ConsoleApp.java
│   │   └── ConsoleObserver.java
│   └── domain/
│       ├── builder/
│       │   ├── PartidaBuilder.java
│       │   ├── TabuleiroBuilder.java
│       │   └── TabuleiroPadraoDirector.java
│       ├── casa/
│       │   ├── Casa.java
│       │   ├── Descanso.java
│       │   ├── Imposto.java
│       │   ├── Inicio.java
│       │   ├── Prisao.java
│       │   ├── Propriedade.java
│       │   └── SorteReves.java
│       ├── command/
│       │   ├── CartaCommand.java
│       │   ├── CartaGanharDinheiro.java
│       │   ├── CartaMoverPara.java
│       │   └── CartaPagarTaxa.java
│       ├── model/
│       │   ├── Dado.java
│       │   ├── Jogador.java
│       │   ├── Negociacao.java
│       │   ├── Partida.java
│       │   └── Tabuleiro.java
│       ├── state/
│       │   ├── EstadoEmDivida.java
│       │   ├── EstadoFalido.java
│       │   ├── EstadoJogador.java
│       │   ├── EstadoLivre.java
│       │   └── EstadoPreso.java
│       └── strategy/
│           ├── AluguelEmpresa.java
│           ├── AluguelTerreno.java
│           └── CalculoAluguelStrategy.java
└── test/java/com/monopolio/
    ├── AluguelStrategyTest.java
    ├── EstadoJogadorTest.java
    ├── FalenciaEBuilderTest.java
    ├── MovimentacaoTest.java
    └── NegociacaoTest.java
    
 ```

### Pré-requisitos
- Java JDK 17 ou superior

- JUnit 5 (para execução dos testes automatizados)

- IDE Java (recomendado: IntelliJ IDEA)

## Como Executar o Projeto
### 1. Clonar o repositório

`````
git clone github.com/williais/MonopolioWill
cd MonopolioWill
``````

### 2. Executar pelo IntelliJ IDEA
Abra o projeto no IntelliJ IDEA.

Certifique-se de que src/main/java esteja marcado como Sources Root e src/test/java como Test Sources Root.

Abra a classe src/main/java/com/monopolio/cli/ConsoleApp.java.

Clique no botão Run (▶) no método main.

### 3. Executar pelo Terminal (javac / java)

```
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out com.monopolio.cli.ConsoleApp
```

## Como Executar os Testes Automatizados
Os testes unitários cobrem movimentação, bônus de volta completa, cálculo de aluguel (Strategy), transições de estado (State), negociações, cartas (Command), falência e validações dos Builders.

Pelo IntelliJ IDEA
Clique com o botão direito sobre o diretório src/test/java/com/monopolio.

Selecione Run 'All Tests'.