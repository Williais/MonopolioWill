package main.java.com.monopolio.cli;

import main.java.com.monopolio.application.JogoFacade;
import main.java.com.monopolio.domain.builder.PartidaBuilder;
import main.java.com.monopolio.domain.builder.TabuleiroPadraoDirector;
import main.java.com.monopolio.domain.casa.Propriedade;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Bem Vindo ao MONOPOLY ---");

        int quantidadeJogadores = lerInteiroMinimo("Quantidade de jogadores (mínimo 2): ", 2);
        double saldoInicial = lerDoublePositivo("Saldo inicial de cada jogador (ex: 1500): ");
        int limiteRodadas = lerInteiroMinimo("Limite de rodadas (0 para ilimitado): ", 0);

        PartidaBuilder builder = new PartidaBuilder()
                .comTabuleiro(new TabuleiroPadraoDirector().construirTabuleiroPadrao())
                .comSaldoInicial(saldoInicial)
                .comBaralhoPadrao()
                .comLimiteRodadas(limiteRodadas)
                .embaralharOrdem(true);

        for (int i = 1; i <= quantidadeJogadores; i++) {
            System.out.print("Nome do jogador " + i + ": ");
            String nome = scanner.nextLine().trim();
            System.out.print("Personagem do jogador " + i + ": ");
            String personagem = scanner.nextLine().trim();
            builder.adicionarJogador(nome, personagem);
        }

        Partida partida = builder.build();
        JogoFacade facade = new JogoFacade(partida);
        facade.registrarObserver(new ConsoleObserver());

        System.out.println("\nOrdem definida dos jogadores:");
        for (int i = 0; i < facade.getJogadores().size(); i++) {
            Jogador j = facade.getJogadores().get(i);
            System.out.println((i + 1) + ". " + j.getNome() + " (" + j.getPersonagem() + ")");
        }

        while (!facade.isEncerrada()) {
            Jogador atual = facade.getJogadorAtual();
            System.out.println("\n----------------------------------------");
            System.out.println("Rodada " + facade.getRodadaAtual() + " | Vez de: " + atual.getNome()
                    + " (" + atual.getPersonagem() + ")");
            System.out.println("Saldo: R$ " + atual.getSaldo()
                    + " | Posição: " + atual.getPosicao()
                    + " | Estado: " + atual.getEstado().getNomeEstado());

            System.out.print("Pressione ENTER para executar o turno...");
            scanner.nextLine();

            facade.executarTurno();

            if (facade.temPropriedadePendenteCompra()) {
                tratarCompraPendente(facade);
            }

            if (atual.isEmDivida()) {
                tratarDivida(facade, atual);
            }

            if (!facade.isEncerrada() && !atual.isFalido()) {
                menuAcoesPosTurno(facade, atual);
            }

            if (!facade.isEncerrada()) {
                facade.avancarTurno();
            }
        }

        exibirResumoFinal(facade);
    }

    private static void tratarCompraPendente(JogoFacade facade) {
        Propriedade p = facade.getPropriedadePendenteCompra();
        System.out.print("Deseja comprar " + p.getNome() + " por R$ " + p.getValorCompra() + "? (S/N): ");
        String resposta = scanner.nextLine().trim().toUpperCase();
        if (resposta.equals("S")) {
            facade.comprarPropriedadePendente();
        } else {
            facade.recusarCompraPendente();
        }
    }

    private static void tratarDivida(JogoFacade facade, Jogador jogador) {
        while (jogador.isEmDivida() && !facade.isEncerrada()) {
            System.out.println("\n[PENDÊNCIA] " + jogador.getNome() + " possui dívida de R$ " + jogador.getDividaPendente()
                    + " | Saldo atual: R$ " + jogador.getSaldo());
            System.out.println("1 - Vender propriedade para o banco (50% do valor)");
            System.out.println("2 - Propor negociação com outro jogador");
            System.out.println("3 - Tentar quitar dívida");
            System.out.println("4 - Declarar falência");
            int opcao = lerInteiroMinimo("Escolha: ", 1);

            switch (opcao) {
                case 1 -> venderPropriedade(facade, jogador);
                case 2 -> realizarNegociacao(facade, jogador);
                case 3 -> {
                    if (!facade.tentarQuitarDividaAtual()) {
                        System.out.println("Saldo ainda insuficiente para quitar a dívida.");
                    }
                }
                case 4 -> facade.declararFalenciaAtual();
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void menuAcoesPosTurno(JogoFacade facade, Jogador jogador) {
        boolean continuar = true;
        while (continuar && !facade.isEncerrada()) {
            System.out.println("\nAções disponíveis para " + jogador.getNome() + ":");
            System.out.println("1 - Melhorar propriedade");
            System.out.println("2 - Propor negociação");
            System.out.println("3 - Ver status dos jogadores");
            System.out.println("4 - Encerrar turno");
            int opcao = lerInteiroMinimo("Escolha: ", 1);

            switch (opcao) {
                case 1 -> melhorarPropriedade(facade, jogador);
                case 2 -> realizarNegociacao(facade, jogador);
                case 3 -> exibirStatusJogadores(facade);
                case 4 -> continuar = false;
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void melhorarPropriedade(JogoFacade facade, Jogador jogador) {
        List<Propriedade> melhoraveis = jogador.getPropriedades().stream()
                .filter(Propriedade::podeMelhorar)
                .toList();

        if (melhoraveis.isEmpty()) {
            System.out.println("Você não possui propriedades disponíveis para melhoria.");
            return;
        }

        for (int i = 0; i < melhoraveis.size(); i++) {
            Propriedade p = melhoraveis.get(i);
            System.out.println((i + 1) + " - " + p.getNome() + " (Nível " + p.getNivelMelhoria()
                    + " | Custo: R$ " + p.getCustoMelhoria() + ")");
        }

        int escolha = lerInteiroMinimo("Escolha a propriedade (0 para cancelar): ", 0);
        if (escolha == 0 || escolha > melhoraveis.size()) {
            return;
        }

        if (!facade.melhorarPropriedade(melhoraveis.get(escolha - 1))) {
            System.out.println("Não foi possível melhorar a propriedade (verifique seu saldo).");
        }
    }

    private static void venderPropriedade(JogoFacade facade, Jogador jogador) {
        List<Propriedade> props = jogador.getPropriedades();
        if (props.isEmpty()) {
            System.out.println("Você não possui propriedades para vender.");
            return;
        }

        for (int i = 0; i < props.size(); i++) {
            Propriedade p = props.get(i);
            System.out.println((i + 1) + " - " + p.getNome() + " (Compra: R$ " + p.getValorCompra() + ")");
        }

        int escolha = lerInteiroMinimo("Escolha a propriedade para vender (0 para cancelar): ", 0);
        if (escolha == 0 || escolha > props.size()) {
            return;
        }

        facade.venderPropriedadeParaBanco(jogador, props.get(escolha - 1));
    }

    private static void realizarNegociacao(JogoFacade facade, Jogador proponente) {
        List<Jogador> outros = facade.getJogadores().stream()
                .filter(j -> !j.equals(proponente) && !j.isFalido())
                .toList();

        if (outros.isEmpty()) {
            System.out.println("Não há outros jogadores disponíveis para negociar.");
            return;
        }

        System.out.println("Com qual jogador deseja negociar?");
        for (int i = 0; i < outros.size(); i++) {
            System.out.println((i + 1) + " - " + outros.get(i).getNome() + " (Saldo: R$ " + outros.get(i).getSaldo() + ")");
        }
        int escolhaReceptor = lerInteiroMinimo("Escolha (0 para cancelar): ", 0);
        if (escolhaReceptor == 0 || escolhaReceptor > outros.size()) {
            return;
        }

        Jogador receptor = outros.get(escolhaReceptor - 1);

        List<Propriedade> oferecidas = selecionarPropriedadeUnica(proponente, "Qual propriedade sua deseja oferecer?");
        double valorOferecido = lerDoubleNaoNegativo("Valor em dinheiro que você oferece (0 para nenhum): ");

        List<Propriedade> solicitadas = selecionarPropriedadeUnica(receptor, "Qual propriedade de " + receptor.getNome() + " deseja solicitar?");
        double valorSolicitado = lerDoubleNaoNegativo("Valor em dinheiro que você solicita (0 para nenhum): ");

        System.out.print(receptor.getNome() + ", você aceita esta negociação? (S/N): ");
        String aceite = scanner.nextLine().trim().toUpperCase();
        if (!aceite.equals("S")) {
            System.out.println("Negociação recusada por " + receptor.getNome() + ".");
            return;
        }

        facade.proporNegociacao(proponente, receptor, oferecidas, solicitadas, valorOferecido, valorSolicitado);
    }

    private static List<Propriedade> selecionarPropriedadeUnica(Jogador dono, String titulo) {
        List<Propriedade> props = dono.getPropriedades();
        List<Propriedade> selecionadas = new ArrayList<>();
        if (props.isEmpty()) {
            return selecionadas;
        }
        System.out.println(titulo);
        for (int i = 0; i < props.size(); i++) {
            System.out.println((i + 1) + " - " + props.get(i).getNome());
        }
        int escolha = lerInteiroMinimo("Escolha (0 para nenhuma): ", 0);
        if (escolha > 0 && escolha <= props.size()) {
            selecionadas.add(props.get(escolha - 1));
        }
        return selecionadas;
    }

    private static void exibirStatusJogadores(JogoFacade facade) {
        System.out.println("\n=== STATUS DOS JOGADORES ===");
        for (Jogador j : facade.getJogadores()) {
            System.out.println("- " + j.getNome() + " (" + j.getPersonagem() + ") | Estado: " + j.getEstado().getNomeEstado()
                    + " | Saldo: R$ " + j.getSaldo()
                    + " | Propriedades: " + j.getPropriedades().size()
                    + " | Patrimônio: R$ " + j.calcularPatrimonioTotal());
        }
    }

    private static void exibirResumoFinal(JogoFacade facade) {
        System.out.println("\n========================================");
        System.out.println("           RESUMO DA PARTIDA            ");
        System.out.println("========================================");
        List<Jogador> ranking = new ArrayList<>(facade.getJogadores());
        ranking.sort(Comparator.comparingDouble(Jogador::calcularPatrimonioTotal).reversed());

        for (int i = 0; i < ranking.size(); i++) {
            Jogador j = ranking.get(i);
            System.out.println((i + 1) + "º " + j.getNome() + " | Estado: " + j.getEstado().getNomeEstado()
                    + " | Saldo: R$ " + j.getSaldo()
                    + " | Patrimônio Total: R$ " + j.calcularPatrimonioTotal());
        }

        Jogador vencedor = facade.getVencedor();
        if (vencedor != null) {
            System.out.println("\nVENCEDOR: " + vencedor.getNome() + " (" + vencedor.getPersonagem() + ")!");
        }
    }

    private static int lerInteiroMinimo(String prompt, int minimo) {
        while (true) {
            System.out.print(prompt);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Digite um número inteiro maior ou igual a " + minimo + ".");
        }
    }

    private static double lerDoublePositivo(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (valor > 0) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Digite um valor numérico positivo.");
        }
    }

    private static double lerDoubleNaoNegativo(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (valor >= 0) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Digite um valor numérico maior ou igual a zero.");
        }
    }
}