import java.util.Scanner;

public class EntradaConsole {

    private final Scanner scanner;

    public EntradaConsole(Scanner scanner) {
        this.scanner = scanner;
    }

    public int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número inteiro.");
            }
        }
    }

    public double lerDecimal(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty() || (entrada.contains(",") && entrada.contains("."))) {
                System.out.println("Valor inválido. Use vírgula ou ponto nos centavos, sem separador de milhar.");
                continue;
            }

            try {
                double valor = Double.parseDouble(entrada.replace(',', '.'));
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // A mensagem de erro é exibida abaixo.
            }

            System.out.println("Valor inválido. Exemplo: 1500,50.");
        }
    }

    public double lerDecimalNaoNegativo(String mensagem) {
        while (true) {
            double valor = lerDecimal(mensagem);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("O valor não pode ser negativo.");
        }
    }

    public double lerPercentual(String mensagem) {
        while (true) {
            double percentual = lerDecimal(mensagem);
            if (percentual >= 0 && percentual <= 100) {
                return percentual;
            }
            System.out.println("O percentual deve estar entre 0 e 100.");
        }
    }

    public String lerNome() {
        while (true) {
            System.out.print("Nome: ");
            String nome = scanner.nextLine().trim();
            if (!nome.isEmpty()) {
                return nome;
            }
            System.out.println("O nome não pode ficar vazio.");
        }
    }

    public int lerMatricula(FolhaPagamento folha) {
        while (true) {
            int matricula = lerInteiro("Matrícula: ");

            if (matricula <= 0) {
                System.out.println("A matrícula deve ser um número positivo.");
            } else if (folha.matriculaExiste(matricula)) {
                System.out.println("Já existe um colaborador com essa matrícula.");
            } else {
                return matricula;
            }
        }
    }
}
