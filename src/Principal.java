import java.util.Scanner;

public class Principal {

    private static final FolhaPagamento folha = new FolhaPagamento();
    private static final Scanner scanner = new Scanner(System.in);
    private static final EntradaConsole entrada = new EntradaConsole(scanner);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = entrada.lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarPadrao();
                    break;
                case 2:
                    cadastrarComissionado();
                    break;
                case 3:
                    cadastrarProducao();
                    break;
                case 4:
                    gerarFolhaPagamento();
                    break;
                case 5:
                    exibirResumo();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Escolha uma opção de 0 a 5.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("===== SISTEMA DE FOLHA DE PAGAMENTO =====");
        System.out.println("1 - Cadastrar Colaborador Padrão");
        System.out.println("2 - Cadastrar Colaborador Comissionado");
        System.out.println("3 - Cadastrar Colaborador de Produção");
        System.out.println("4 - Gerar Folha de Pagamento");
        System.out.println("5 - Exibir Resumo da Folha");
        System.out.println("0 - Sair do Programa");
    }

    private static void cadastrarPadrao() {
        System.out.println("\n--- Cadastro de Colaborador Padrão ---");
        int matricula = entrada.lerMatricula(folha);
        String nome = entrada.lerNome();

        cadastrar(new ColaboradorPadrao(matricula, nome));
    }

    private static void cadastrarComissionado() {
        System.out.println("\n--- Cadastro de Colaborador Comissionado ---");
        int matricula = entrada.lerMatricula(folha);
        String nome = entrada.lerNome();
        double vendas = entrada.lerDecimalNaoNegativo("Valor de vendas (R$): ");
        double percentual = entrada.lerPercentual("Percentual de comissão (0 a 100): ");

        cadastrar(new ColaboradorComissionado(matricula, nome, vendas, percentual));
    }

    private static void cadastrarProducao() {
        System.out.println("\n--- Cadastro de Colaborador de Produção ---");
        int matricula = entrada.lerMatricula(folha);
        String nome = entrada.lerNome();
        int quantidade = entrada.lerInteiro("Quantidade de peças: ");

        while (quantidade < 0) {
            System.out.println("A quantidade de peças não pode ser negativa.");
            quantidade = entrada.lerInteiro("Quantidade de peças: ");
        }

        double valorPorPeca = entrada.lerDecimalNaoNegativo("Valor por peça (R$): ");
        cadastrar(new ColaboradorProducao(matricula, nome, quantidade, valorPorPeca));
    }

    private static void cadastrar(Colaborador colaborador) {
        try {
            folha.cadastrar(colaborador);
            System.out.println("Colaborador cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Não foi possível cadastrar: " + e.getMessage());
        }
    }

    private static void gerarFolhaPagamento() {
        if (folha.estaVazia()) {
            System.out.println("\nNenhum colaborador cadastrado.");
            return;
        }

        System.out.println("\n========== FOLHA DE PAGAMENTO ==========");
        for (Colaborador colaborador : folha.getColaboradores()) {
            colaborador.exibirDados();
            System.out.println("Salário final.....: "
                    + Colaborador.formatarMoeda(colaborador.calcularSalarioFinal()));
            System.out.println("----------------------------------------");
        }
    }

    private static void exibirResumo() {
        if (folha.estaVazia()) {
            System.out.println("\nNenhum colaborador cadastrado.");
            return;
        }

        System.out.println("\n========== RESUMO DA FOLHA ==========");
        System.out.println("Quantidade de colaboradores: " + folha.getQuantidadeColaboradores());
        System.out.println("Total da folha.............: "
                + Colaborador.formatarMoeda(folha.calcularTotal()));
        System.out.println("Média salarial.............: "
                + Colaborador.formatarMoeda(folha.calcularMediaSalarial()));
    }
}
