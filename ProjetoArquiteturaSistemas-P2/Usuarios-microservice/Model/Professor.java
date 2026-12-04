package Model;

public class Professor extends Usuario {

    public Professor(String nome, String matricula, String senha) {
        super(nome, matricula, senha);

    }

    @Override
    public boolean carregarPermissoes(String senha) {
        if (senha.equals(this.getSenha())) {
            System.out.println("Professor "+getNome()+" autenticado com sucesso!");
            return true;
        } else {
            System.out.println("Professor "+getNome()+" não pode ser autenticado.");
            return false;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Professor{" +
                '}';
    }
}

