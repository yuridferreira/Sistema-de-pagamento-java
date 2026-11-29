import java.util.Locale;

public abstract class Colaborador {

    public static final double SALARIO_BASE = 2000.00;

    private final int matricula;
    private final String nome;

    protected Colaborador(int matricula, String nome) {
        if (matricula <= 0) {
            throw new IllegalArgumentException("A matrícula deve ser positiva.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio.");
        }

        this.matricula = matricula;
        this.nome = nome.trim();
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return SALARIO_BASE;
    }

    public abstract String getTipo();

    public abstract double calcularSalarioFinal();

    public void exibirDados() {
        System.out.println("Matrícula.........: " + matricula);
        System.out.println("Nome..............: " + nome);
        System.out.println("Tipo..............: " + getTipo());
        System.out.println("Salário base......: " + formatarMoeda(SALARIO_BASE));
    }

    public static String formatarMoeda(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %,.2f", valor);
    }

    protected static void validarValorNaoNegativo(double valor, String campo) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException(campo + " deve ser um valor válido e não negativo.");
        }
    }
}
