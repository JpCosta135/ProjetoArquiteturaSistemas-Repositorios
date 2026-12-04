package Controller;
import Model.Projetor;
import Service.ProjetorService;
import java.util.List;

public class EquipamentosController {
    private final ProjetorService service;

    public EquipamentosController(ProjetorService service) {
        this.service = service;
    }

    public Projetor realizarCadastroProjetor(String nome, String codigo, boolean disponivel) {
        return service.cadastrar(nome, codigo, disponivel);
    }
    public void atualizarProjetor(String codigo, String nome, String codigoNovo, boolean estado) {
        service.atualizar(codigo, nome, codigoNovo, estado);
    }
    public Projetor alterarDisponibilidade(String codigo, boolean disponivel) {
        return service.alterarDisponibilidade(codigo, disponivel);
    }
    public void removerProjetor(String codigo) {
        service.remover(codigo);
    }
    public Projetor lerProjetor(String codigo) {
        return service.buscar(codigo);
    }

    public List<Projetor> listarProjetores() {
        return service.listar();
    }
}