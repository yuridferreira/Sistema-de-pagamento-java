import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FolhaPagamento {

    private final List<Colaborador> colaboradores = new ArrayList<>();

    public void cadastrar(Colaborador colaborador) {
        if (colaborador == null) {
            throw new IllegalArgumentException("O colaborador não pode ser nulo.");
        }
        if (matriculaExiste(colaborador.getMatricula())) {
            throw new IllegalArgumentException(
                    "Já existe um colaborador com a matrícula " + colaborador.getMatricula() + ".");
        }

        colaboradores.add(colaborador);
    }

    public boolean matriculaExiste(int matricula) {
        for (Colaborador colaborador : colaboradores) {
            if (colaborador.getMatricula() == matricula) {
                return true;
            }
        }
        return false;
    }

    public List<Colaborador> getColaboradores() {
        return Collections.unmodifiableList(colaboradores);
    }

    public int getQuantidadeColaboradores() {
        return colaboradores.size();
    }

    public boolean estaVazia() {
        return colaboradores.isEmpty();
    }

    public double calcularTotal() {
        double total = 0;
        for (Colaborador colaborador : colaboradores) {
            total += colaborador.calcularSalarioFinal();
        }
        return total;
    }

    public double calcularMediaSalarial() {
        if (estaVazia()) {
            return 0;
        }
        return calcularTotal() / getQuantidadeColaboradores();
    }
}
