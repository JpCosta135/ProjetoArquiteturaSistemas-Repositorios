package Controller;
import Repository.UsuariosRepository;
import Service.CadastroUsuario;

public class UsuariosController {
    private UsuariosRepository repositorio;

    public UsuariosController(UsuariosRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void realizarAutenticacao(String matricula, String senha) {
        if (repositorio.getUsuario(matricula) == null) {
            System.out.println("Usuário não encontrado!");
        }
        repositorio.getUsuario(matricula).autenticar(senha);
    }

    public void realizarCadastro(byte tipo, String nome, String matricula, String senha, CadastroUsuario cadastro) {
        cadastro.efetuarCadastro(tipo,nome,matricula,senha);
    }




}
