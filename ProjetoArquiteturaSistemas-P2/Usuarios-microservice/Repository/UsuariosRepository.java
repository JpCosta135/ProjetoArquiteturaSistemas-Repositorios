package Repository;
import Controller.UsuariosController;
import Model.Usuario;
import java.util.Hashtable;

public class UsuariosRepository {
    private Hashtable <String, Usuario> usuarios;
    private static UsuariosRepository instancia = null;
    private UsuariosController controlador;

    private UsuariosRepository() {
        usuarios = new Hashtable<>();
        this.controlador = new UsuariosController(this);
    }
    public static synchronized UsuariosRepository getInstancia() {
        if (instancia == null) {
            instancia = new UsuariosRepository();
        }
        return instancia;
    }

    public void adicionarUsuario(Usuario u) {
        usuarios.put(u.getMatricula(),u);
    }
    public Usuario getUsuario(String matricula ) {
        Usuario usuario;
        usuario = usuarios.get(matricula);
        return usuario;
    }
    public void removerUsuario(String matricula) {
        usuarios.remove(matricula);
    }
    public void setUsuario(String matricula,String nome, String matriculaNova,String senha) {
        Usuario u =
        usuarios.get(matricula);
        if (u == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }
        if (!matricula.equals(matriculaNova) && usuarios.containsKey(matriculaNova)) {
            System.out.println("Já existe um usuário com essa matrícula!");
            return;
        }
            u.setNome(nome);
            u.setSenha(senha);
            u.setMatricula(matriculaNova);
            usuarios.remove(matricula);
            usuarios.put(matriculaNova, u);
    }

}