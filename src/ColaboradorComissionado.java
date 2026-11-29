import java.util.Locale;

public class ColaboradorComissionado extends Colaborador {

    private final double valorVendas;
    private final double percentualComissao;

    public ColaboradorComissionado(int matricula, String nome,
            double valorVendas, double percentualComissao) {
        super(matricula, nome);
        validarValorNaoNegativo(valorVendas, "O valor de vendas");
        validarValorNaoNegativo(percentualComissao, "O percentual de comissão");

        if (percentualComissao > 100) {
            throw new IllegalArgumentException("O percentual de comissão deve estar entre 0 e 100.");
        }

        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
    }

    public double getValorVendas() {
        return valorVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public double calcularComissao() {
        return valorVendas * percentualComissao / 100.0;
    }

    @Override
    public String getTipo() {
        return "Comissionado";
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularComissao();
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Valor de vendas...: " + formatarMoeda(valorVendas));
        System.out.println("Percentual........: "
                + String.format(Locale.forLanguageTag("pt-BR"), "%.2f%%", percentualComissao));
        System.out.println("Comissão..........: " + formatarMoeda(calcularComissao()));
    }
}
