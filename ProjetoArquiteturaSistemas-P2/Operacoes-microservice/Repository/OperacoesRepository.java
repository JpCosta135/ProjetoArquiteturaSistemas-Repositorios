package Repository;
import Model.Emprestimo;
import java.util.ArrayList;
import java.util.List;

public class OperacoesRepository {
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionar(Emprestimo e) {
        emprestimos.add(e);
    }
    public Emprestimo buscarAtivoPorCodigo(String codigo) {
        for (Emprestimo e : emprestimos)
            if (e.isAtivo() && e.getCodigo().equals(codigo)) return e;
        return null;
    }
    public Emprestimo buscarAtivoPorMatricula(String matricula) {
        for (Emprestimo e : emprestimos)
            if (e.isAtivo() && e.getMatricula().equals(matricula)) return e;
        return null;
    }


}