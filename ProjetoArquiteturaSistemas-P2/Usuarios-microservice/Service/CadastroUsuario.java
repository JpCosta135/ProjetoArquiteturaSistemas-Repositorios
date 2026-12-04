package Service;
import Model.Usuario;
import Repository.UsuariosRepository;

public class CadastroUsuario {
    private UsuariosRepository repositorio;

    public CadastroUsuario(UsuariosRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void efetuarCadastro(byte tipo, String nome, String matricula, String senha) {
        FactoryUsuario fabrica = new FactoryUsuario();
        Usuario usuario = fabrica.createUsuario(tipo, nome, matricula, senha);
        repositorio.adicionarUsuario(usuario);
    }
    public void removerUsuario(String matricula) {
        if (repositorio.getUsuario(matricula) != null) {
            repositorio.removerUsuario(matricula);
        } else {
            System.out.println("Usuário não encontrado!");
        }
    }
    public void atualizarUsuario(String matricula, String nome, String matriculaNova, String senha) {
        if (repositorio.getUsuario(matricula) != null) {
            repositorio.setUsuario(matricula, nome, matriculaNova, senha);
        } else {
            System.out.println("Usuário não encontrado!");
        }
    }
    public Usuario lerUsuario(String matricula) {
        return repositorio.getUsuario(matricula);
    }

}
