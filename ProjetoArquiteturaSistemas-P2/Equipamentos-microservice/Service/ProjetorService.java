package Service;
import Model.Projetor;
import Repository.EquipamentosRepository;
import java.util.List;

public class ProjetorService {
    private final EquipamentosRepository repositorio;

    public ProjetorService(EquipamentosRepository repositorio) {
        this.repositorio = repositorio;
    }

    public Projetor cadastrar(String nome, String codigo, boolean disponivel) {
        if (nome == null || nome.isBlank() || codigo == null || codigo.isBlank())
            throw new EquipamentosException("Nome e código são obrigatórios.");
        if (repositorio.getProjetor(codigo) != null)
            throw new EquipamentosException("Já existe projetor com este código.");

        Projetor p = new Projetor(nome, codigo, disponivel);
        repositorio.adicionarProjetor(p);
        return p;
    }

    public Projetor buscar(String codigo) {
        Projetor p = repositorio.getProjetor(codigo);
        if (p == null) throw new EquipamentosException("Projetor não encontrado.");
        return p;
    }

    public List<Projetor> listar() { return repositorio.listarProjetores(); }

    public void atualizar(String codigo, String nome, String codigoNovo, boolean disponivel) {
        buscar(codigo);
        if (!codigo.equals(codigoNovo) && repositorio.getProjetor(codigoNovo) != null)
            throw new EquipamentosException("Já existe projetor com o novo código.");
        repositorio.setProjetor(codigo, nome, codigoNovo, disponivel);
    }

    // usado pelo serviço de Operações ao emprestar e devolver
    public Projetor alterarDisponibilidade(String codigo, boolean disponivel) {
        Projetor p = buscar(codigo);
        p.setDisponivel(disponivel);
        return p;
    }

    public void remover(String codigo) {
        buscar(codigo);
        repositorio.removerProjetor(codigo);
    }
}