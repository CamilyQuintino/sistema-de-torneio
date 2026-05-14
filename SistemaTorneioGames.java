import java.util.Scanner;

public class SistemaTorneioGames {
    static final int MAX_JOGADORES = 8;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nomes = new String[MAX_JOGADORES];
        int[] pontuacoes = new int[MAX_JOGADORES];
        int quantidadeJogadores = 0;
        int opcao = 0;

        while (opcao != 5) {
            exibirMenu();
            opcao = lerInteiro(entrada, "Escolha uma opcao: ");

            if (opcao == 1) {
                quantidadeJogadores = cadastrarJogador(entrada, nomes, quantidadeJogadores);
            } else if (opcao == 2) {
                registrarPontuacao(entrada, nomes, pontuacoes, quantidadeJogadores);
            } else if (opcao == 3) {
                exibirRanking(nomes, pontuacoes, quantidadeJogadores);
            } else if (opcao == 4) {
                buscarJogador(entrada, nomes, pontuacoes, quantidadeJogadores);
            } else if (opcao == 5) {
                encerrarTorneio(nomes, pontuacoes, quantidadeJogadores);
            } else {
                opcaoInvalida();
            }
        }

        entrada.close();
    }

    public static void exibirMenu() {
        System.out.println();
        System.out.println("=== SISTEMA DE TORNEIO DE GAMES ===");
        System.out.println("1 - Cadastrar Jogador");
        System.out.println("2 - Registrar Pontuacao");
        System.out.println("3 - Exibir Ranking");
        System.out.println("4 - Buscar Jogador");
        System.out.println("5 - Encerrar Torneio");
    }

    public static int cadastrarJogador(Scanner entrada, String[] nomes, int quantidadeJogadores) {
        if (quantidadeJogadores == MAX_JOGADORES) {
            System.out.println("Torneio cheio! Nao e possivel cadastrar mais jogadores.");
            return quantidadeJogadores;
        }

        System.out.print("Digite o nome do jogador: ");
        String nome = entrada.nextLine();

        nomes[quantidadeJogadores] = nome;
        quantidadeJogadores++;

        System.out.println("Jogador \"" + nome + "\" cadastrado com sucesso! (" + quantidadeJogadores + "/8)");
        return quantidadeJogadores;
    }

    public static void registrarPontuacao(Scanner entrada, String[] nomes, int[] pontuacoes, int quantidadeJogadores) {
        System.out.print("Nome do jogador: ");
        String nome = entrada.nextLine();

        int posicao = buscarPosicaoJogador(nomes, quantidadeJogadores, nome);

        if (posicao == -1) {
            System.out.println("Jogador nao encontrado no torneio.");
            return;
        }

        int pontuacao = lerInteiro(entrada, "Pontuacao: ");

        if (pontuacao < 0) {
            System.out.println("Pontuacoes negativas nao sao permitidas.");
            return;
        }

        pontuacoes[posicao] = pontuacao;
        System.out.println("Pontuacao de " + nomes[posicao] + " registrada: " + pontuacao + " pontos.");
    }

    public static void exibirRanking(String[] nomes, int[] pontuacoes, int quantidadeJogadores) {
        String[] nomesRanking = new String[MAX_JOGADORES];
        int[] pontuacoesRanking = new int[MAX_JOGADORES];

        for (int i = 0; i < quantidadeJogadores; i++) {
            nomesRanking[i] = nomes[i];
            pontuacoesRanking[i] = pontuacoes[i];
        }

        ordenarPorPontuacao(nomesRanking, pontuacoesRanking, quantidadeJogadores);

        System.out.println("=== RANKING DO TORNEIO ===");

        if (quantidadeJogadores == 0) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        for (int i = 0; i < quantidadeJogadores; i++) {
            System.out.print((i + 1) + ". " + nomesRanking[i] + " - ");

            if (pontuacoesRanking[i] == 0) {
                System.out.println("sem pontuacao");
            } else {
                System.out.println(pontuacoesRanking[i] + " pts");
            }
        }
    }

    public static void buscarJogador(Scanner entrada, String[] nomes, int[] pontuacoes, int quantidadeJogadores) {
        System.out.print("Nome do jogador: ");
        String nome = entrada.nextLine();

        int posicao = buscarPosicaoJogador(nomes, quantidadeJogadores, nome);

        if (posicao == -1) {
            System.out.println("Jogador nao encontrado no torneio.");
        } else {
            System.out.println("Jogador: " + nomes[posicao] + " | Pontuacao atual: " + pontuacoes[posicao] + " pts");
        }
    }

    public static void encerrarTorneio(String[] nomes, int[] pontuacoes, int quantidadeJogadores) {
        System.out.println("=== TORNEIO ENCERRADO ===");

        if (quantidadeJogadores == 0) {
            System.out.println("Nenhum jogador cadastrado. Encerrando...");
            return;
        }

        int posicaoCampeao = 0;

        for (int i = 1; i < quantidadeJogadores; i++) {
            if (pontuacoes[i] > pontuacoes[posicaoCampeao]) {
                posicaoCampeao = i;
            }
        }

        System.out.println("Campeao: " + nomes[posicaoCampeao] + " com " + pontuacoes[posicaoCampeao] + " pontos!");
        System.out.println("Parabens ao vencedor!");
    }

    public static void opcaoInvalida() {
        System.out.println("Opcao invalida. Tente novamente.");
    }

    public static int buscarPosicaoJogador(String[] nomes, int quantidadeJogadores, String nomeBuscado) {
        for (int i = 0; i < quantidadeJogadores; i++) {
            if (nomes[i].equalsIgnoreCase(nomeBuscado)) {
                return i;
            }
        }

        return -1;
    }

    public static void ordenarPorPontuacao(String[] nomes, int[] pontuacoes, int quantidadeJogadores) {
        for (int i = 0; i < quantidadeJogadores - 1; i++) {
            for (int j = 0; j < quantidadeJogadores - 1 - i; j++) {
                if (pontuacoes[j] < pontuacoes[j + 1]) {
                    trocarPontuacoes(pontuacoes, j, j + 1);
                    trocarNomes(nomes, j, j + 1);
                }
            }
        }
    }

    public static void trocarPontuacoes(int[] pontuacoes, int posicaoA, int posicaoB) {
        int auxiliar = pontuacoes[posicaoA];
        pontuacoes[posicaoA] = pontuacoes[posicaoB];
        pontuacoes[posicaoB] = auxiliar;
    }

    public static void trocarNomes(String[] nomes, int posicaoA, int posicaoB) {
        String auxiliar = nomes[posicaoA];
        nomes[posicaoA] = nomes[posicaoB];
        nomes[posicaoB] = auxiliar;
    }

    public static int lerInteiro(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            if (entrada.hasNextInt()) {
                int numero = entrada.nextInt();
                entrada.nextLine();
                return numero;
            }

            System.out.println("Digite um numero valido.");
            entrada.nextLine();
        }
    }
}
